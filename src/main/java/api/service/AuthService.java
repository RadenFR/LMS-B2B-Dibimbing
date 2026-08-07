package api.service;

import api.client.AuthSession;
import api.client.GraphQlClient;
import api.config.CredentialsConfig;
import api.models.request.login.LoginVariable;
import api.models.response.login.LoginResponse;
import api.utils.ApiResponse;
import api.utils.TestDataLoader;
import io.restassured.response.Response;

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

        LoginVariable variables = new LoginVariable(
                email,
                password,
                companyId
        );

        Response response = GraphQlClient.execute(query, variables);

        // Debug
        System.out.println("===== LOGIN RESPONSE =====");
        System.out.println("Status Code : " + response.getStatusCode());
        System.out.println(response.asPrettyString());

//        // Validasi GraphQL Error
//        if (response.jsonPath().getList("data.login.errors") != null
//                && !response.jsonPath().getList("data.login.errors").isEmpty()) {
//
//            throw new RuntimeException(
//                    "Failed to login : "
//                            + response.jsonPath().getList("data.login.errors")
//            );
//        }

        // Ambil cookie jika tersedia
        String sid = response.getCookie("sid_b2b");

        if (sid != null && !sid.isBlank()) {
            AuthSession.setSessionCookie(sid);
            System.out.println("SID Cookie : " + sid);
        } else {
            System.out.println("sid_b2b cookie tidak ditemukan, lanjut menggunakan session yang tersedia.");
        }

        System.out.println("Cookies      : " + response.getCookies());
        System.out.println("Set-Cookie   : " + response.getHeader("Set-Cookie"));

        LoginResponse loginResponse = response.as(LoginResponse.class);

        return new ApiResponse<>(
                response.getStatusCode(),
                response.getHeaders(),
                loginResponse
        );
    }
}