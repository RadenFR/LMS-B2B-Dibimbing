package test.api.login;

import org.testng.Assert;
import org.testng.annotations.Test;
import api.client.AuthSession;
import api.config.CredentialsConfig;
import api.models.response.login.LoginResponse;
import api.service.AuthService;
import api.utils.ApiResponse;

public class LoginServiceTest {

    @Test(groups = {"smoke"})
    public void userAdminSuccessfullyLogIn() {
        String email = CredentialsConfig.EMAIL;
        String password = CredentialsConfig.PASSWORD;
        String companyId = CredentialsConfig.COMPANY_ID;

        ApiResponse<LoginResponse> loginResponse = AuthService.postLogin(
                email,
                password,
                companyId
        );

        LoginResponse responseBody = loginResponse.getResponseBody();

        // Json path -> "data.login.user.email"

        Assert.assertEquals(responseBody.data.login.user.username, email);
        Assert.assertEquals(responseBody.data.login.user.companyId, companyId);
        Assert.assertEquals(responseBody.data.login.user.role, "admin");

        // Verify session cookie is active and valid for next requests
        Assert.assertTrue(AuthSession.isSessionActive());
    }
}
