package ui.locators;

import ui.core.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class EmployeeLocator extends BasePage {

    public EmployeeLocator(WebDriver driver) {super(driver);}

    //---------- MENU EMPLOYEE ----------
    @FindBy(id = "layout-desktop-menu-item-box-employee")
    protected WebElement menuEmployee;


    //---------- NOTIFICATION ----------
    @FindBy(xpath = "//*[contains(text(),'Success') or contains(text(),'Berhasil')]")
    protected WebElement successMessage;

    @FindBy(xpath = "//*[contains(text(),'Failed') or contains(text(),'Gagal')]")
    protected WebElement failedMessage;

    @FindBy(xpath = "//*[contains(text(),'Failed') or contains(text(),'The user with this email is already registered, please use another email')]")
    protected WebElement messageFailedEmail;

    @FindBy(xpath = "//*[contains(text(),'Failed') or contains(text(),'The division cannot be deleted because the division has been used by the employee')]")
    protected WebElement messageFailedDeleteProgram;


    //---------- HALAMAN AWAL ----------
    @FindBy(id = "button-add-employee")
    protected WebElement buttonAddEmployee;

    @FindBy(id = "button-detail-employee-0")
    protected WebElement buttonDetailEmployee;

    @FindBy(xpath = "//input[@placeholder='Search name, e-mail, phone...']")
    protected WebElement inputSearchBar;


    //---------- FORM ADD EMPLOYEE ----------
    @FindBy(id = "name")
    protected WebElement inputEmployeeName;

    @FindBy(id = "employeeId")
    protected WebElement inputEmployeeId;

    @FindBy(id = "email")
    protected WebElement inputEmail;

    @FindBy(id = "phoneNumber")
    protected WebElement inputPhoneNumber;

    @FindBy(id = "division")
    protected WebElement clickDivision;

    @FindBy(xpath = "//option[contains(text(),'Ini contoh tambah QA')]")
    protected WebElement selectDivision;

    @FindBy(id = "employeeRole")
    protected WebElement inputEmployeeRole;

    @FindBy(id = "button-add-employee-submit")
    protected WebElement buttonSubmitEmployee;


    //---------- FORM PROGRAM STUDI ----------
    @FindBy(id = "tabs-admin-employee--tab-1")
    protected WebElement tabProgram;

    @FindBy(id = "add-division-button")
    protected WebElement addProgramStudi;

    @FindBy(id = "name")
    protected WebElement nameProgramStudi;

    @FindBy(id = "description")
    protected WebElement descriptionProgramStudi;

    @FindBy(id = "add-division-confirm-button")
    protected WebElement confrimProgram;

    @FindBy(xpath = "//input[@placeholder='Search program studi...']")
    protected WebElement inputSearchBarProgram;

    @FindBy(id = "detail-division-button")
    protected WebElement detailProgram;


    //---------- EDIT PROGRAM ----------
    @FindBy(id = "edit-division-button")
    protected WebElement editProgram;

    @FindBy(id = "edit-division-confirm-button")
    protected WebElement confrimEditProgram;


    //---------- DELETE PROGRAM ----------
    @FindBy(id = "delete-division-button")
    protected WebElement buttonDelete;

    @FindBy(id = "delete-division-confirm-button")
    protected WebElement confirmDelete;


    //---------- DETAIL PAGE ----------
    @FindBy(id = "edit-employee-button")
    protected WebElement buttonEditEmployee;

    @FindBy(id = "delete-employee-button")
    protected WebElement buttonDeleteEmployee;


    //---------- FORM UPDATE ----------
    @FindBy(id = "edit-employee-name-input")
    protected WebElement editEmployeeName;

    @FindBy(id = "edit-employee-employee-id-input")
    protected WebElement editEmployeeID;

    @FindBy(id = "edit-employee-email-input")
    protected WebElement editEmployeeEmail;

    @FindBy(id = "edit-employee-phone-number-input")
    protected WebElement editEmployeePhoneNumber;

    @FindBy(id = "edit-employee-division-select")
    protected WebElement editEmployeeDivision;

    @FindBy(xpath = "//option[contains(text(),'QA Fachrul')]")
    protected WebElement selectEditEmployeeDivision;

    @FindBy(id = "edit-employee-employee-role-input")
    protected WebElement editEmployeeRole;

    @FindBy(id = "edit-employee-gender-radio-male")
    protected WebElement editRadioMale;

    @FindBy(id = "edit-employee-gender-radio-female")
    protected WebElement editRadioFemale;

    @FindBy(id = "edit-employee-birth-date-input")
    protected WebElement editBirthDate;

    @FindBy(id = "edit-employee-address-textarea")
    protected WebElement editAddress;

    @FindBy(id = "edit-employee-nik-input")
    protected WebElement editNik;

    @FindBy(id = "edit-employee-npwp-input")
    protected WebElement editNpwp;

    @FindBy(id = "edit-employee-save-changes-button")
    protected WebElement buttonSubmitEditEmployee;

    //---------- DELETE EMPLOYEE ----------
    @FindBy(id = "confirm-delete-button")
    protected WebElement confirmDeleteEmployee;
}
