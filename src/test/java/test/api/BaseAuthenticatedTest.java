package test.api;

import api.client.AuthSession;
import org.testng.annotations.BeforeSuite;
import api.service.AuthService;

public abstract class BaseAuthenticatedTest {

    @BeforeSuite(alwaysRun = true)
    public void authenticate() {
        System.out.println("=== LOGIN START ===");
        AuthService.postLogin();
        System.out.println("=== LOGIN END ===");
    }
}
