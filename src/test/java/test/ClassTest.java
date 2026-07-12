package test;

import core.BaseTest;
import core.DriverManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;
import page.ClassPage;
import page.EmployeePage;
import page.LoginPage;

public class ClassTest extends BaseTest {

    private static final Logger logger = LogManager.getLogger(ClassTest.class);

    @Test(priority = 1, groups = {"smoke"}, description = "Add Class")
    public void TC_CLS_001() {

        logger.info("Mulai Test");
        LoginPage loginPage = new LoginPage(DriverManager.getDriver());
        ClassPage classPage = new ClassPage(DriverManager.getDriver());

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
