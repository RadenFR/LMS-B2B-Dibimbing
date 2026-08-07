package test.ui.program;

import core.BaseTest;
import core.DriverManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import test.ui.EmployeeTest;
import ui.pages.EmployeePage;
import ui.pages.LoginPage;

public class ProgramTest extends BaseTest {

    private static final Logger logger = LogManager.getLogger(EmployeeTest.class);
    private LoginPage loginPage;
    private EmployeePage employeePage;

    @BeforeMethod(alwaysRun = true)
    public void setUpPage() {
        System.out.println("=== EmployeeTest BeforeMethod ===");
        System.out.println("Driver : " + DriverManager.getDriver());

        loginPage = new LoginPage(DriverManager.getDriver());
        employeePage = new EmployeePage(DriverManager.getDriver());

        System.out.println("LoginPage : " + loginPage);
        System.out.println("EmployeePage : " + employeePage);
    }

    @Test(groups = {"ui"}, description = "Tambah program studi")
    public void TC_EMP_001() {

        logger.info("Mulai Test");

        logger.info("User Login");
        loginPage.login(config.getProperty("standardUser"), config.getProperty("password"));

        logger.info("Akses Menu Employee");
        employeePage.menuEmployee();

        logger.info("Akses Tab Program Studi");
        employeePage.addProgramStudi("Ini contoh tambah QA",
                "contoh deskripsi QA");

        logger.info("Verify user sukses menambahkan data employee");
        Assert.assertTrue(employeePage.verifySuccessMessage(),
                "User berhasil menambahkan data employee");
    }

    @Test(groups = {"ui"}, description = "Edit program studi")
    public void TC_EMP_008() {

        logger.info("Mulai Test");

        logger.info("User Login");
        loginPage.login(config.getProperty("standardUser"), config.getProperty("password"));

        logger.info("Akses Menu Employee");
        employeePage.menuEmployee();

        logger.info("Akses tab program studi");
        employeePage.editProgramStudi("Ini contoh tambah QA",
                "QA Fachrul",
                "Fachrul QA");

        logger.info("Verify user sukses update program studi");
        Assert.assertTrue(employeePage.verifySuccessMessage(),
                "User berhasil update program studi");

    }

    @Test(groups = {"ui"}, description = "Hapus program studi")
    public void TC_EMP_014() {

        logger.info("Mulai Test");

        logger.info("User Login");
        loginPage.login(config.getProperty("standardUser"), config.getProperty("password"));

        logger.info("Akses Menu Employee");
        employeePage.menuEmployee();

        logger.info("Akses tab program studi");
        employeePage.deleteProgramStudi("QA Fachrul");

        logger.info("Verify user gagal hapus program");
        Assert.assertTrue(employeePage.verifySuccessMessage(),
                "User seharusnya bisa menghapus program");
    }
}
