package test;

import core.BaseTest;
import core.DriverManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;
import page.LoginPage;

public class LoginTest extends BaseTest {

    private static final Logger logger = LogManager.getLogger(LoginTest.class);

    @Test(priority = 1, groups = {"smoke"}, description = "Login dengan user dan pass terdaftar")
    public void TC_LGN_001() {

        logger.info("Memulai test login dengan credenrial standard user");
        LoginPage loginPage = new LoginPage(DriverManager.getDriver());

        logger.info("User login dengan standard user");
        loginPage.login(config.getProperty("standardUser"), config.getProperty("password"));

        logger.info("Verify user sukses login dan melihat welcome message");
        Assert.assertTrue(loginPage.verifuSuccessLogin(),
                "User should be redirected to the inventory page after successful login");

        logger.info("TestLoginSuccess sudah dijalankan dengan sukses");

    }

    @Test(priority = 2, groups = {"smoke"}, description = "Login dengan username tidak terdaftar")
    public void TC_LGN_002() {

        logger.info("Memulai test login dengan username tidak terdaftar");
        LoginPage loginPage = new LoginPage(DriverManager.getDriver());

        logger.info("User login dengan standard user");
        loginPage.login(config.getProperty("failedUser"), config.getProperty("password"));

        logger.info("Verify user gagal login dan melihat error message");
        Assert.assertTrue(loginPage.verifyFailedLogin(),
                "User should be redirected to the inventory page after successful login");

        logger.info("TestLoginFailed sudah dijalankan dengan sukses");
    }

    @Test(priority = 3, groups = {"smoke"}, description = "Login dengan password salah")
    public void TC_LGN_003() {

        logger.info("Memulai test login dengan password salah");
        LoginPage loginPage = new LoginPage(DriverManager.getDriver());

        logger.info("User login dengan standard user");
        loginPage.login(config.getProperty("standardUser"), config.getProperty("failedPassword"));

        logger.info("Verify user gagal login dan melihat error message");
        Assert.assertTrue(loginPage.verifyFailedLogin(),
                "User should be redirected to the inventory page after successful login");

        logger.info("Test salah password sudah dijalankan dengan sukses");
    }

    @Test(priority = 4, groups = {"smoke"}, description = "Login dengan mengkosongkan username dan password")
    public void TC_LGN_004() {

        logger.info("Memulai test login dengan mengkosongkan textfield");
        LoginPage loginPage = new LoginPage(DriverManager.getDriver());

        logger.info("User login dengan standard user");
        loginPage.login(config.getProperty("emptyUser"), config.getProperty("emptyPassword"));

        logger.info("Verify user gagal login dan melihat error message");
        Assert.assertTrue(loginPage.verifyFailedLogin(),
                "User should be redirected to the inventory page after successful login");

        logger.info("Test salah password sudah dijalankan dengan sukses");
    }

    @Test(priority = 5, groups = {"smoke"}, description = "Login dengan mengkosongkan username")
    public void TC_LGN_005() {

        logger.info("Memulai test Login dengan mengkosongkan username");
        LoginPage loginPage = new LoginPage(DriverManager.getDriver());

        logger.info("User login dengan standard user");
        loginPage.login(config.getProperty("emptyUser"), config.getProperty("password"));

        logger.info("Verify user gagal login dan melihat error message");
        Assert.assertTrue(loginPage.verifyFailedLogin(),
                "User should be redirected to the inventory page after successful login");

        logger.info("Test salah password sudah dijalankan dengan sukses");
    }

    @Test(priority = 6, groups = {"smoke"}, description = "Login dengan mengkosongkan password")
    public void TC_LGN_006() {

        logger.info("Memulai test Login dengan mengkosongkan password");
        LoginPage loginPage = new LoginPage(DriverManager.getDriver());

        logger.info("User login dengan standard user");
        loginPage.login(config.getProperty("standardUser"), config.getProperty("emptyPassword"));

        logger.info("Verify user gagal login dan melihat error message");
        Assert.assertTrue(loginPage.verifyFailedLogin(),
                "User should be redirected to the inventory page after successful login");

        logger.info("Test salah password sudah dijalankan dengan sukses");
    }
}
