package test.api.login;

import org.testng.Assert;
import org.testng.annotations.Test;
import api.models.response.user.MeResponse;
import api.service.UserService;
import api.utils.ApiResponse;
import api.utils.Utils;
import test.api.BaseAuthenticatedTest;

public class UserServiceTest extends BaseAuthenticatedTest {

    @Test
    public void authenticateUserCanGetMeQuery() {
        ApiResponse<MeResponse> response = UserService.getMe();
        MeResponse responseBody = response.getResponseBody();

        Assert.assertNotNull(responseBody.data.me.id);
        Assert.assertNotNull(responseBody.data.me.name);
        Utils.assertValidEmail(responseBody.data.me.email);
        Assert.assertNotNull(responseBody.data.me.phoneNumber);
        Assert.assertNotNull(responseBody.data.me.role);
    }
}
