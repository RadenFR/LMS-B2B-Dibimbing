package page;

import core.BasePage;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class EmployeePage extends BasePage {

    public EmployeePage(WebDriver driver) {super(driver);}

    //MENU EMPLOYEE
    @FindBy(id = "layout-desktop-menu-item-box-employee")
    private WebElement menuEmployee;

    //NOTIFICATION
    @FindBy(xpath = "//*[contains(text(),'Success') or contains(text(),'Berhasil')]")
    private WebElement successMessage;

    @FindBy(xpath = "//*[contains(text(),'Failed') or contains(text(),'Gagal')]")
    private WebElement failedMessage;

    //HALAMAN AWAL EMPLOYEE
    @FindBy(id = "button-add-employee")
    private WebElement buttonAddEmployee;

    @FindBy(id = "button-detail-employee-0")
    private WebElement buttonDetailEmployee;

    @FindBy(id = "input-admin-employee-search")
    private WebElement buttonSearh;

    @FindBy(xpath = "//input[@placeholder='Search name, e-mail, phone...']")
    private WebElement inputSearchBar;

    @FindBy(id = "menu-button-admin-employee-action")
    private WebElement actionMenu;

    @FindBy(id = "menu-list-admin-employee-action-menuitem-:r2o:")
    private WebElement buttonTransfer;

    //TRANSFER EMPLOYEE
    @FindBy(xpath = "//input[@placeholder='Search name, ID...']")
    private WebElement inputSearchBarTransfer;

    @FindBy(xpath = "//td[text()='Fachrul']/following-sibling::td/button")
    private WebElement btnAddEmployee;

    @FindBy(xpath = "//button[.//*[name()='svg']]")
    private WebElement btnCloseEmployee;

    @FindBy(id = "field-:r15t:")
    private WebElement clickTransferProgram;

    @FindBy(xpath = "//button[normalize-space()='Transfer Employee']")
    private WebElement btnTransferEmployee;

    //FORM ADD EMPLOYEE
    @FindBy(id = "name")
    private WebElement inputEmployeeName;

    @FindBy(id = "employeeId")
    private WebElement inputEmployeeId;

    @FindBy(id = "email")
    private WebElement inputEmail;

    @FindBy(id = "phoneNumber")
    private WebElement inputPhoneNumber;

    @FindBy(id = "division")
    private WebElement clickDivision;

    @FindBy(xpath = "//option[contains(text(),'Program Fachrul')]")
    private WebElement selectDivision;

    @FindBy(id = "employeeRole")
    private WebElement inputEmployeeRole;

    @FindBy(id = "button-add-employee-submit")
    private WebElement buttonSubmitEmployee;

    //PROGRAM STUDI
    @FindBy(id = "tabs-admin-employee--tab-1")
    private WebElement tabProgram;

    @FindBy(id = "add-division-button")
    private WebElement addProgramStudi;

    @FindBy(id = "name")
    private WebElement nameProgramStudi;

    @FindBy(id = "description")
    private WebElement descriptionProgramStudi;

    @FindBy(id = "add-division-confirm-button")
    private WebElement confrimProgram;

    @FindBy(xpath = "//input[@placeholder='Search program studi...']")
    private WebElement inputSearchBarProgram;

    @FindBy(id = "detail-division-button")
    private WebElement detailProgram;

    @FindBy(id = "edit-division-button")
    private WebElement editProgram;

    @FindBy(id = "edit-division-confirm-button")
    private WebElement confrimEditProgram;

    @FindBy(id = "delete-division-button")
    private WebElement buttonDelete;

    @FindBy(id = "delete-division-confirm-button")
    private WebElement confirmDelete;

    //DETAIL PAGE
    @FindBy(id = "edit-employee-button")
    private WebElement buttonEditEmployee;

    @FindBy(id = "delete-employee-button")
    private WebElement buttonDeleteEmployee;

    //FORM UPDATE
    @FindBy(id = "edit-employee-name-input")
    private WebElement editEmployeeName;

    @FindBy(id = "edit-employee-employee-id-input")
    private WebElement editEmployeeID;

    @FindBy(id = "edit-employee-email-input")
    private WebElement editEmployeeEmail;

    @FindBy(id = "edit-employee-phone-number-input")
    private WebElement editEmployeePhoneNumber;

    @FindBy(id = "edit-employee-division-select")
    private WebElement editEmployeeDivision;

    @FindBy(xpath = "//option[contains(text(),'Fachrul QA')]")
    private WebElement selectEditEmployeeDivision;

    @FindBy(id = "edit-employee-employee-role-input")
    private WebElement editEmployeeRole;

    @FindBy(id = "edit-employee-save-changes-button")
    private WebElement buttonSubmitEditEmployee;

    //DELETE
    @FindBy(id = "confirm-delete-button")
    private WebElement confirmDeleteEmployee;

    public void menuEmployee() {
        waitForElementToBeVisible(menuEmployee);
        menuEmployee.click();
        waitForElementToBeVisible(buttonDetailEmployee);
    }

    public void addEmployee() {
        waitForElementToBeVisible(buttonAddEmployee);
        buttonAddEmployee.click();
        inputEmployeeName.sendKeys("Fachrul");
        inputEmployeeId.sendKeys("12345");
        inputEmail.sendKeys("fachrul@gmail.com");
        inputPhoneNumber.sendKeys("089712223301");
        clickDivision.click();
        wait.until(ExpectedConditions.visibilityOf(selectDivision));
        selectDivision.click();
        inputEmployeeRole.sendKeys("Member");
        waitForElementToBeVisible(buttonSubmitEmployee);
        buttonSubmitEmployee.click();
    }

    public void searhEmployee() {
        waitForElementToBeVisible(menuEmployee);
        menuEmployee.click();
        waitForElementToBeVisible(inputSearchBar);
        inputSearchBar.sendKeys("Fachrul");
    }

    public void updateEmployee() {
        waitForElementToBeVisible(buttonDetailEmployee);
        buttonDetailEmployee.click();
        waitForElementToBeVisible(buttonEditEmployee);
        buttonEditEmployee.click();
        waitForElementToBeVisible(editEmployeeName);
        editEmployeeName.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        editEmployeeName.sendKeys(Keys.DELETE);
        editEmployeeName.sendKeys("Raden Fachrul");
        editEmployeeID.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        editEmployeeID.sendKeys(Keys.DELETE);
        editEmployeeID.sendKeys("QA04");
        editEmployeeEmail.sendKeys(Keys.chord(Keys.CONTROL,"a"));
        editEmployeeEmail.sendKeys(Keys.DELETE);
        editEmployeeEmail.sendKeys("radenfachrul@gmail.com");
        editEmployeePhoneNumber.sendKeys(Keys.chord(Keys.CONTROL,"a"));
        editEmployeePhoneNumber.sendKeys(Keys.DELETE);
        editEmployeePhoneNumber.sendKeys("089777665541");
        editEmployeeDivision.click();
        selectEditEmployeeDivision.click();
        editEmployeeRole.sendKeys(Keys.chord(Keys.CONTROL,"a"));
        editEmployeeRole.sendKeys(Keys.DELETE);
        editEmployeeRole.sendKeys("Admin");
        waitForElementToBeVisible(buttonSubmitEditEmployee);
        buttonSubmitEditEmployee.click();
        waitForElementToBeVisible(buttonEditEmployee);

    }

    //DELETE EMPLOYEE
    public void deleteEmployee() {
        waitForElementToBeVisible(buttonDetailEmployee);
        buttonDetailEmployee.click();
        waitForElementToBeVisible(buttonDeleteEmployee);
        buttonDeleteEmployee.click();
        waitForElementToBeVisible(confirmDeleteEmployee);
        confirmDeleteEmployee.click();
    }

    //ADD PROGRAM STUDI
    public void addProgramStudi() {
        waitForElementToBeVisible(tabProgram);
        tabProgram.click();
        waitForElementToBeVisible(addProgramStudi);
        addProgramStudi.click();
        waitForElementToBeVisible(nameProgramStudi);
        nameProgramStudi.sendKeys("Program Fachrul");
        descriptionProgramStudi.sendKeys("Ini Program Baru");
        confrimProgram.click();
    }

    public void editProgramStudi() {
        waitForElementToBeVisible(tabProgram);
        tabProgram.click();
        waitForElementToBeVisible(inputSearchBarProgram);
        inputSearchBarProgram.click();
        inputSearchBarProgram.sendKeys("Program Fachrul");
        waitForElementToBeVisible(detailProgram);
        detailProgram.click();
        waitForElementToBeVisible(editProgram);
        editProgram.click();
        waitForElementToBeVisible(nameProgramStudi);
        nameProgramStudi.sendKeys(Keys.chord(Keys.CONTROL,"a"));
        nameProgramStudi.sendKeys(Keys.DELETE);
        nameProgramStudi.sendKeys("Fachrul QA");
        descriptionProgramStudi.sendKeys(Keys.chord(Keys.CONTROL,"a"));
        descriptionProgramStudi.sendKeys(Keys.DELETE);
        descriptionProgramStudi.sendKeys("Fachrul QA Batch 04");
        confrimEditProgram.click();
    }

    public void deleteProgramStudi() {
        waitForElementToBeVisible(tabProgram);
        tabProgram.click();
        waitForElementToBeVisible(inputSearchBarProgram);
        inputSearchBarProgram.click();
        inputSearchBarProgram.sendKeys("Fachrul QA");
        waitForElementToBeVisible(detailProgram);
        detailProgram.click();
        waitForElementToBeVisible(editProgram);
        editProgram.click();
        waitForElementToBeVisible(buttonDelete);
        buttonDelete.click();
        waitForElementToBeVisible(confirmDelete);
        confirmDelete.click();

    }

    //NOTIFICATION
    public boolean verifySuccessMessage() {
        waitForElementToBeVisible(successMessage);
        return successMessage.isDisplayed();
    }

    public boolean verifyFailedMessage() {
        waitForElementToBeVisible(failedMessage);
        return failedMessage.isDisplayed();
    }
}
