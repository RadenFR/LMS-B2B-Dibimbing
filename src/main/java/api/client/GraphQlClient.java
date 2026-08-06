package api.client;

import api.config.EnvConfig;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.util.Map;

public class GraphQlClient {

    public static Response execute(String query) {
        return execute(query, Map.of());
    }

    public static Response execute(String query, Object vars) {

        boolean isDebug = EnvConfig.IS_DEBUG.equalsIgnoreCase("true");

        RequestSpecification request = RestAssured
                .given()
                .baseUri(EnvConfig.BASE_URL)
                .contentType(ContentType.JSON);

        String sessionCookie = AuthSession.getSessionCookie();

        if (sessionCookie != null && !sessionCookie.isBlank()) {
            request.cookie("sid_b2b", sessionCookie);
        }

        if (isDebug) {
            request.log().all();
        }

        Response response = request
                .body(Map.of(
                        "query", query,
                        "variables", vars
                ))
                .post("/graphql");

        System.out.println("========== REQUEST ==========");
        System.out.println(query);
        System.out.println(vars);

        System.out.println("========== RESPONSE ==========");
        System.out.println(response.asPrettyString());
        System.out.println("Status : " + response.statusCode());

        return response;
    }
}