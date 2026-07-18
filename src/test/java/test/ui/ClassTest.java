package test.ui;

import core.BaseTest;
import core.DriverManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import ui.pages.ClassPage;
import ui.pages.LoginPage;

public class ClassTest extends BaseTest {

    private static final Logger logger = LogManager.getLogger(ClassTest.class);
    private LoginPage loginPage;
    private ClassPage classPage;

    @BeforeMethod(alwaysRun = true)
    public void setUpPage() {
        System.out.println("=== EmployeeTest BeforeMethod ===");
        System.out.println("Driver : " + DriverManager.getDriver());

        loginPage = new LoginPage(DriverManager.getDriver());
        classPage = new ClassPage(DriverManager.getDriver());

        System.out.println("LoginPage : " + loginPage);
        System.out.println("ClassPage : " + classPage);
    }

    @Test(priority = 1, groups = {"smoke"}, description = "Add Class")
    public void TC_CLS_001() {

        logger.info("Mulai Test");

        logger.info("User Login");
        loginPage.login(config.getProperty("standardUser"), config.getProperty("password"));

        logger.info("Akses Menu Class");
        classPage.menuClass();

        logger.info("Input Class");
        classPage.addClass();

        logger.info("Verify user sukses login dan melihat welcome message");
        Assert.assertTrue(classPage.verifySuccessMessage(),
                "User berhasil menambahkan data employee");
    }
}
