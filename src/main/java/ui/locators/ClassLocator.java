package ui.locators;

import ui.core.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ClassLocator extends BasePage {

    public ClassLocator(WebDriver driver) {super(driver);}

    //MENU CLASS
    @FindBy(id = "layout-desktop-menu-item-box-class")
    protected WebElement menuClass;

    //NOTIFICATION
    @FindBy(xpath = "//*[contains(text(),'Success') or contains(text(),'Berhasil')]")
    protected WebElement successMessage;

    @FindBy(xpath = "//*[contains(text(),'Failed') or contains(text(),'Gagal')]")
    protected WebElement failedMessage;

    // ---------- HALAMAN AWAL CLASS ----------
    @FindBy(xpath = "//button[contains(text(),'Add New Class')]")
    protected WebElement buttonAddNewClass;

    @FindBy(xpath = "//input[@placeholder='Search class...']")
    protected WebElement inputSearchBar;

    @FindBy(id = "bootcamp-card-edit-manage-content-button")
    protected WebElement editClass;

    @FindBy(id = "bootcamp-card-delete-class-button")
    protected WebElement deleteClass;

    @FindBy(xpath = "//button[contains(text(),'Hapus')]")
    protected WebElement confirmDelete;


    //DETAIL CLASS
    @FindBy(id = "create-class-page-title-input")
    protected WebElement titleClass;

    @FindBy(xpath = "//div[@role='textbox' and @contenteditable='true']")
    protected WebElement descriptionEditor;

    @FindBy(xpath = "//button[contains(.,'Select Angkatan')]")
    protected WebElement buttonAngkatan;

    @FindBy(xpath = "//button[contains(text(),'2024 Ganjil')]")
    protected WebElement selectAngkatan;

    @FindBy(xpath = "//button[contains(.,'Program Studi')]")
    protected WebElement buttonProgramStudi;

    @FindBy(xpath = "//button[contains(.,'Business')]")
    protected WebElement selectClassProgram;

    @FindBy(id = "create-class-page-start-date-input")
    protected WebElement clickStartDate;

    @FindBy(id = "create-class-page-end-date-input")
    protected WebElement clickEndDate;

    @FindBy(id = "date-this-month-22")
    protected WebElement selectStartDate;

    @FindBy(id = "date-this-month-30")
    protected WebElement selectEndDate;

    @FindBy(id = "apply-button")
    protected WebElement applyDate;

    @FindBy(id = "create-class-page-enrollment-key-input")
    protected WebElement enrollKey;

    @FindBy(id = "update-class-step1-next-button")
    protected WebElement buttonNext1;

    //ASSESMENT COMPONENT
    @FindBy(id = "update-class-step2-avg-test-score-percentage-checkbox")
    protected WebElement ceklisAverage;

    @FindBy(id = "update-class-step2-avg-test-score-percentage-input")
    protected WebElement inputAverage;

    @FindBy(id = "update-class-step2-next-button")
    protected WebElement buttonNext2;

    //REVIEW
    @FindBy(id = "update-class-step3-next-button")
    protected WebElement buttonNext3;
}
