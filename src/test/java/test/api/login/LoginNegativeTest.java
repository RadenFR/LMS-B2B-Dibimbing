package test.api.login;

import api.config.CredentialsConfig;
import org.testng.Assert;
import org.testng.annotations.Test;
import api.models.response.login.LoginResponse;
import api.service.AuthService;
import api.utils.ApiResponse;

public class LoginNegativeTest {

    @Test(groups = {"api"})
    public void loginFailedWhenUsernameIsEmpty() {

        ApiResponse<LoginResponse> response =
                AuthService.postLogin(
                        "",
                        CredentialsConfig.PASSWORD,
                        CredentialsConfig.COMPANY_ID
                );

        Assert.assertEquals(response.getStatusCode(), 200);

        LoginResponse body = response.getResponseBody();

        Assert.assertNull(body.data.login.user);

        Assert.assertNotNull(body.data.login.errors);
        Assert.assertFalse(body.data.login.errors.isEmpty());

        Assert.assertEquals(
                body.data.login.errors.get(0).field,
                "usernameOrEmail"
        );
    }

    @Test(groups = {"api"})
    public void loginFailedWhenPasswordIsEmpty() {

        ApiResponse<LoginResponse> response =
                AuthService.postLogin(
                        CredentialsConfig.EMAIL,
                        "",
                        CredentialsConfig.COMPANY_ID
                );

        Assert.assertEquals(response.getStatusCode(), 200);

        LoginResponse body = response.getResponseBody();

        Assert.assertNull(body.data.login.user);

        Assert.assertNotNull(body.data.login.errors);

        Assert.assertEquals(
                body.data.login.errors.get(0).field,
                "usernameOrEmail"
        );

        Assert.assertEquals(
                body.data.login.errors.get(0).message,
                "wrong username or password"
        );
    }
}