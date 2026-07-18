package api.client;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import api.config.EnvConfig;

import java.util.Map;

public class GraphQlClient {

    public static Response execute(String query) {
        return execute(query, Map.of());
    }

    public static Response execute(String query, Object vars) {
        boolean isDebug = EnvConfig.IS_DEBUG.equals("true");

        RequestSpecification requestSpecification = RestAssured.given()
                .baseUri(EnvConfig.BASE_URL)
                .contentType(ContentType.JSON);

        if (isDebug) {
            requestSpecification.log().all();
        }

        String sessionCookie = AuthSession.getSessionCookie();

        System.out.println("Session Cookie = " + sessionCookie);

        if (sessionCookie != null) {
            requestSpecification.cookie("sid_b2b", sessionCookie);
        }

        Response response = requestSpecification
                .body(Map.of(
                        "query", query,
                        "variables", vars
                ))
                .when()
                .post("/graphql");

        System.out.println(response.getCookies());
        System.out.println(response.getHeader("Set-Cookie"));
        System.out.println(response.asPrettyString());

        String sid = response.getCookie("sid_b2b");

        if (sid == null) {
            throw new RuntimeException("Login succeeded but sid_b2b cookie missing");
        }

        System.out.println("===== GRAPHQL QUERY =====");
        System.out.println(query);

        System.out.println("===== VARIABLES =====");
        System.out.println(vars);

        System.out.println("========== RESPONSE ==========");
        System.out.println("Status : " + response.statusCode());

        System.out.println("Headers:");
        response.getHeaders().forEach(System.out::println);

        System.out.println("Cookies:");
        System.out.println(response.getCookies());

        System.out.println("Set-Cookie:");
        System.out.println(response.getHeader("Set-Cookie"));
        System.out.println("==============================");

        ValidatableResponse validatableResponse = response.then();
        if (isDebug) {
            validatableResponse.log().all();
        }

        return validatableResponse.extract().response();
    }
}
