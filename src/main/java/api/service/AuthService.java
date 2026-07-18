package api.service;

import io.restassured.response.Response;
import api.client.AuthSession;
import api.client.GraphQlClient;
import api.config.CredentialsConfig;
import api.models.request.login.LoginVariable;
import api.models.response.login.LoginResponse;
import api.utils.ApiResponse;
import api.utils.TestDataLoader;

public class AuthService {

    public static ApiResponse<LoginResponse> postLogin() {
        return postLogin(
                CredentialsConfig.EMAIL,
                CredentialsConfig.PASSWORD,
                CredentialsConfig.COMPANY_ID
        );
    }

    public static ApiResponse<LoginResponse> postLogin(String email, String password, String companyId) {
        String query = TestDataLoader.load("mutations/Login.graphql");

        LoginVariable variables = new LoginVariable(email, password, companyId);

        Response response = GraphQlClient.execute(
                query,
                variables
        );

        // GraphQL-level validation
        if (response.jsonPath().getList("data.login.errors") != null) {
            throw new RuntimeException("Failed to login: "
                    + response.jsonPath().getString("data.login.errors")
            );
        }

        String sid = response.getCookie("sid_b2b");

        if (sid == null) {
            throw new RuntimeException("Login succeeded but sid_b2b cookie missing");
        }

        System.out.println(response.getCookies());
        System.out.println(response.getDetailedCookies());
        System.out.println(response.getHeader("Set-Cookie"));

        AuthSession.setSessionCookie(sid);
        System.out.println("SET SID = " + AuthSession.getSessionCookie());
        System.out.println("SID: " + sid);

        LoginResponse loginResponse = response.as(LoginResponse.class);

        return new ApiResponse<>(
                response.getStatusCode(),
                response.getHeaders(),
                loginResponse
        );
    }
}
