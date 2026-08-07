package test.ui.login;

import core.BaseTest;
import core.DriverManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import ui.pages.LoginPage;

public class LoginTest extends BaseTest {

    private static final Logger logger = LogManager.getLogger(LoginTest.class);
    private LoginPage loginPage;

    @BeforeMethod(alwaysRun = true)
    public void setUpPage() {
        System.out.println("=== LoginTest BeforeMethod ===");
        System.out.println("Driver : " + DriverManager.getDriver());

        loginPage = new LoginPage(DriverManager.getDriver());

        System.out.println("LoginPage : " + loginPage);
    }

    @Test(priority = 1, groups = {"ui"}, description = "Login dengan user dan pass terdaftar")
    public void TC_LGN_001() {

        logger.info("Memulai test login dengan credenrial standard user");

        logger.info("User login dengan standard user");
        loginPage.login(config.getProperty("standardUser"), config.getProperty("password"));

        logger.info("Verify user sukses login dan melihat welcome message");
        Assert.assertTrue(loginPage.verifuSuccessLogin(),
                "User should be redirected to the inventory page after successful login");

        logger.info("TestLoginSuccess sudah dijalankan dengan sukses");

    }
}
