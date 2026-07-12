package test;

import core.BaseTest;
import core.DriverManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;
import page.EmployeePage;
import page.LoginPage;

public class EmployeeTest extends BaseTest {

    private static final Logger logger = LogManager.getLogger(EmployeeTest.class);

    @Test(priority = 1, groups = {"smoke"}, description = "Tambah program studi")
    public void TC_EMP_001() {
        logger.info("Mulai Test");
        LoginPage loginPage = new LoginPage(DriverManager.getDriver());
        EmployeePage employeePage = new EmployeePage(DriverManager.getDriver());

        logger.info("User Login");
        loginPage.login(config.getProperty("standardUser"), config.getProperty("password"));

        logger.info("Akses Menu Employee");
        employeePage.menuEmployee();

        logger.info("Akses Tab Program Studi");
        employeePage.addProgramStudi();

        logger.info("Verify user sukses menambahkan data employee");
        Assert.assertTrue(employeePage.verifySuccessMessage(),
                "User berhasil menambahkan data employee");
    }

    @Test(priority = 2, groups = {"smoke"}, description = "Tambah data employee")
    public void TC_EMP_002() {

        logger.info("Mulai Test");
        LoginPage loginPage = new LoginPage(DriverManager.getDriver());
        EmployeePage employeePage = new EmployeePage(DriverManager.getDriver());

        logger.info("User Login");
        loginPage.login(config.getProperty("standardUser"), config.getProperty("password"));

        logger.info("Akses Menu Employee");
        employeePage.menuEmployee();

        logger.info("Input employee");
        employeePage.addEmployee();

        logger.info("Verify user sukses menambahkan data employee");
        Assert.assertTrue(employeePage.verifySuccessMessage(),
                "User berhasil menambahkan data employee");
    }

    @Test(priority = 3, groups = {"smoke"}, description = "Edit program studi")
    public void TC_EMP_003() {

        logger.info("Mulai Test");
        LoginPage loginPage = new LoginPage(DriverManager.getDriver());
        EmployeePage employeePage = new EmployeePage(DriverManager.getDriver());

        logger.info("User Login");
        loginPage.login(config.getProperty("standardUser"), config.getProperty("password"));

        logger.info("Akses Menu Employee");
        employeePage.menuEmployee();

        logger.info("Akses tab program studi");
        employeePage.editProgramStudi();

        logger.info("Verify user sukses update program studi");
        Assert.assertTrue(employeePage.verifySuccessMessage(),
                "User berhasil menambahkan data employee");

    }

    @Test(priority = 3, groups = {"smoke"}, description = "Edit data employee")
    public void TC_EMP_004() {

        logger.info("Mulai Test");
        LoginPage loginPage = new LoginPage(DriverManager.getDriver());
        EmployeePage employeePage = new EmployeePage(DriverManager.getDriver());

        logger.info("User Login");
        loginPage.login(config.getProperty("standardUser"), config.getProperty("password"));

        logger.info("Akses Menu Employee");
        employeePage.menuEmployee();

        logger.info("Cari Employee");
        employeePage.searhEmployee();

        logger.info("Update Employee");
        employeePage.updateEmployee();

        logger.info("Verify user sukses menambahkan data employee");
        Assert.assertTrue(employeePage.verifySuccessMessage(),
                "User berhasil update data employee");
    }

    @Test(priority = 3, groups = {"smoke"}, description = "Delete Employee")
    public void TC_EMP_005() {

        logger.info("Mulai Test");
        LoginPage loginPage = new LoginPage(DriverManager.getDriver());
        EmployeePage employeePage = new EmployeePage(DriverManager.getDriver());

        logger.info("User Login");
        loginPage.login(config.getProperty("standardUser"), config.getProperty("password"));

        logger.info("Akses Menu Employee");
        employeePage.menuEmployee();

        logger.info("Cari Employee");
        employeePage.searhEmployee();

        logger.info("Delete Employee");
        employeePage.deleteEmployee();

        logger.info("Verify user sukses menambahkan data employee");
        Assert.assertTrue(employeePage.verifySuccessMessage(),
                "User berhasil hapus data employee");
    }

    @Test(priority = 6, groups = {"smoke"}, description = "Delete Program Studi")
    public void TC_EMP_006() {

        logger.info("Mulai Test");
        LoginPage loginPage = new LoginPage(DriverManager.getDriver());
        EmployeePage employeePage = new EmployeePage(DriverManager.getDriver());

        logger.info("User Login");
        loginPage.login(config.getProperty("standardUser"), config.getProperty("password"));

        logger.info("Akses Menu Employee");
        employeePage.menuEmployee();

        logger.info("Akses tab program studi");
        employeePage.deleteProgramStudi();

        logger.info("Verify user sukses menambahkan data employee");
        Assert.assertTrue(employeePage.verifySuccessMessage(),
                "User berhasil hapus data program studi");
    }
}
