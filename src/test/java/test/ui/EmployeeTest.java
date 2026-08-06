package test.ui;

import core.BaseTest;
import core.DriverManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import ui.pages.EmployeePage;
import ui.pages.LoginPage;

public class EmployeeTest extends BaseTest {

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

    @Test(priority = 1, groups = {"ui"}, description = "Tambah program studi")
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

//    @Test(priority = 2, groups = {"ui"}, description = "Tambah program studi tanpa deskripsi")
//    public void TC_EMP_002() {
//
//        logger.info("Mulai Test");
//
//        logger.info("User Login");
//        loginPage.login(config.getProperty("standardUser"), config.getProperty("password"));
//
//        logger.info("Akses Menu Employee");
//        employeePage.menuEmployee();
//
//        logger.info("Akses Tab Program Studi");
//        employeePage.addProgramStudi("Contoh program tanpa deskripsi",
//                "");
//
//        logger.info("Verify user sukses menambahkan data employee");
//        Assert.assertEquals(
//                employeePage.getDescriptionValidationMessage(),
//                "Please fill out this field."
//        );
//    }

    @Test(priority = 3, groups = {"ui"}, description = "Tambah data employee")
    public void TC_EMP_003() {

        logger.info("Mulai Test");

        logger.info("User Login");
        loginPage.login(config.getProperty("standardUser"), config.getProperty("password"));

        logger.info("Akses Menu Employee");
        employeePage.menuEmployee();

        logger.info("Input employee");
        employeePage.addEmployee("Fachrul",
                "12345",
                "fachrul@gmail.com",
                "89765110001",
                "Member");

        logger.info("Verify user sukses menambahkan data employee");
        Assert.assertTrue(employeePage.verifySuccessMessage(),
                "User berhasil menambahkan data employee");
    }

//    @Test(priority = 4, groups = {"ui"}, description = "Tambah data employee dengan id yang sama")
//    public void TC_EMP_004() {
//
//        logger.info("Mulai Test");
//
//        logger.info("User Login");
//        loginPage.login(config.getProperty("standardUser"), config.getProperty("password"));
//
//        logger.info("Akses Menu Employee");
//        employeePage.menuEmployee();
//
//        logger.info("Input employee");
//        employeePage.addEmployee("Raden",
//                "12345",
//                "raden@gmail.com",
//                "89765110002",
//                "Member");
//
//        logger.info("Verify user sukses menambahkan data employee");
//        Assert.assertTrue(employeePage.verifySuccessMessage(),
//                "User berhasil menambahkan data employee");
//    }
//
//    @Test(priority = 5, groups = {"ui"}, description = "Tambah data employee dengan format email tidak sesuai")
//    public void TC_EMP_005() {
//
//        logger.info("Mulai Test");
//
//        logger.info("User Login");
//        loginPage.login(config.getProperty("standardUser"), config.getProperty("password"));
//
//        logger.info("Akses Menu Employee");
//        employeePage.menuEmployee();
//
//        logger.info("Input employee");
//        employeePage.addEmployee("Ramzy",
//                "23456",
//                "raden",
//                "89765110003",
//                "Member");
//
//        logger.info("Verify user sukses menambahkan data employee");
//        Assert.assertTrue(employeePage.verifySuccessMessage(),
//                "User berhasil menambahkan data employee");
//    }
//
//    @Test(priority = 6, groups = {"ui"}, description = "Tambah data employee dengan email duplikat")
//    public void TC_EMP_006() {
//
//        logger.info("Mulai Test");
//
//        logger.info("User Login");
//        loginPage.login(config.getProperty("standardUser"), config.getProperty("password"));
//
//        logger.info("Akses Menu Employee");
//        employeePage.menuEmployee();
//
//        logger.info("Input employee");
//        employeePage.addEmployee("Raden 2",
//                "34567",
//                "raden@gmail.com",
//                "89765110004",
//                "Member");
//
//        logger.info("Verify user gagal menambahkan data employee");
//        Assert.assertTrue(employeePage.verifyMessageEmail(),
//                "Sistem menampilkan pesan error email sudah terdaftar");
//    }
//
//    @Test(priority = 7, groups = {"ui"}, description = "Tambah data employee dengan no hp duplikat")
//    public void TC_EMP_007() {
//
//        logger.info("Mulai Test");
//
//        logger.info("User Login");
//        loginPage.login(config.getProperty("standardUser"), config.getProperty("password"));
//
//        logger.info("Akses Menu Employee");
//        employeePage.menuEmployee();
//
//        logger.info("Input employee");
//        employeePage.addEmployee("Raden 3",
//                "34567",
//                "raden3@gmail.com",
//                "89765110001",
//                "Member");
//
//        logger.info("Verify user sukses menambahkan data employee");
//        Assert.assertTrue(employeePage.verifySuccessMessage(),
//                "User berhasil menambahkan data employee");
//    }

    @Test(priority = 8, groups = {"ui"}, description = "Edit program studi")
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

    @Test(priority = 9, groups = {"ui"}, description = "Edit data employee")
    public void TC_EMP_009() {

        logger.info("Mulai Test");

        logger.info("User Login");
        loginPage.login(config.getProperty("standardUser"), config.getProperty("password"));

        logger.info("Akses Menu Employee");
        employeePage.menuEmployee();

        logger.info("Cari Employee");
        employeePage.searhEmployee("Fachrul");

        logger.info("Update Employee");
        employeePage.updateEmployee("Raden Fachrul",
                "QA04",
                "rfachrul@gmail.com",
                "89765110001",
                "Employee",
                "22012000",
                "Jln Moch Toha",
                "1234567890123451",
                "0987654321234561");

        logger.info("Verify user sukses update data employee");
        Assert.assertTrue(employeePage.verifySuccessMessage(),
                "User berhasil update data employee");
    }

//    @Test(priority = 10, groups = {"ui"}, description = "Hapus program studi yang memiliki employee")
//    public void TC_EMP_010() {
//
//        logger.info("Mulai Test");
//
//        logger.info("User Login");
//        loginPage.login(config.getProperty("standardUser"), config.getProperty("password"));
//
//        logger.info("Akses Menu Employee");
//        employeePage.menuEmployee();
//
//        logger.info("Akses tab program studi");
//        employeePage.deleteProgramStudi("QA Fachrul");
//
//        logger.info("Verify user gagal hapus program");
//        Assert.assertTrue(employeePage.verifyFailedDeleteProgram());
//    }

    @Test(priority = 11, groups = {"ui"}, description = "Delete Employee")
    public void TC_EMP_011() {

        logger.info("Mulai Test");

        logger.info("User Login");
        loginPage.login(config.getProperty("standardUser"), config.getProperty("password"));

        logger.info("Akses Menu Employee");
        employeePage.menuEmployee();

        logger.info("Cari Employee");
        employeePage.searhEmployee("Raden Fachrul");

        logger.info("Delete Employee");
        employeePage.deleteEmployee();

        logger.info("Verify user sukses menambahkan data employee");
        Assert.assertTrue(employeePage.verifySuccessMessage(),
                "User berhasil hapus data employee");
    }

//    @Test(priority = 12, groups = {"ui"}, description = "Delete Employee")
//    public void TC_EMP_012() {
//
//        logger.info("Mulai Test");
//
//        logger.info("User Login");
//        loginPage.login(config.getProperty("standardUser"), config.getProperty("password"));
//
//        logger.info("Akses Menu Employee");
//        employeePage.menuEmployee();
//
//        logger.info("Cari Employee");
//        employeePage.searhEmployee("Raden");
//
//        logger.info("Delete Employee");
//        employeePage.deleteEmployee();
//
//        logger.info("Verify user sukses menambahkan data employee");
//        Assert.assertTrue(employeePage.verifySuccessMessage(),
//                "User berhasil hapus data employee");
//    }
//
//    @Test(priority = 13, groups = {"ui"}, description = "Delete Employee")
//    public void TC_EMP_013() {
//
//        logger.info("Mulai Test");
//
//        logger.info("User Login");
//        loginPage.login(config.getProperty("standardUser"), config.getProperty("password"));
//
//        logger.info("Akses Menu Employee");
//        employeePage.menuEmployee();
//
//        logger.info("Cari Employee");
//        employeePage.searhEmployee("Ramzy");
//
//        logger.info("Delete Employee");
//        employeePage.deleteEmployee();
//
//        logger.info("Verify user sukses menambahkan data employee");
//        Assert.assertTrue(employeePage.verifySuccessMessage(),
//                "User berhasil hapus data employee");
//    }

    @Test(priority = 14, groups = {"ui"}, description = "Hapus program studi")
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
