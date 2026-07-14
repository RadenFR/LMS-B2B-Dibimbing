package pages;

import core.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ClassPage extends BasePage {

    public ClassPage(WebDriver driver) { super(driver);}

    //MENU CLASS
    @FindBy(id = "layout-desktop-menu-item-box-class")
    private WebElement menuClass;

    //NOTIFICATION
    @FindBy(xpath = "//*[contains(text(),'Success') or contains(text(),'Berhasil')]")
    private WebElement successMessage;

    @FindBy(xpath = "//*[contains(text(),'Failed') or contains(text(),'Gagal')]")
    private WebElement failedMessage;

    //HALAMAN AWAL CLASS
    @FindBy(xpath = "//button[.//div[text()='Add New Class']]")
    private WebElement buttonAddNewClass;

    //DETAIL CLASS
    @FindBy(id = "create-class-page-title-input")
    private WebElement titleClass;

    @FindBy(xpath = "//div[@role='textbox' and @contenteditable='true']")
    private WebElement descriptionEditor;

    @FindBy(id = "menu-button-:r142:")
    private WebElement clickAngkatan;

    @FindBy(xpath = "//option[contains(text(),'2024 Ganjil')]")
    private WebElement selectAngkatan;

    @FindBy(id = "menu-button-:r149:")
    private WebElement clickProgramStudi;

    @FindBy(xpath = "//option[contains(text(),'Business')]")
    private WebElement selectClassDivision;

    @FindBy(id = "create-class-page-start-date-input")
    private WebElement clickStartDate;

    @FindBy(id = "create-class-page-end-date-input")
    private WebElement clickEndDate;

    @FindBy(id = "date-this-month-22")
    private WebElement selectStartDate;

    @FindBy(id = "date-this-month-30")
    private WebElement selectEndDate;

    @FindBy(id = "apply-button")
    private WebElement applyDate;

    @FindBy(id = "update-class-step1-enrollment-key-input")
    private WebElement enrollKey;

    @FindBy(id = "update-class-step1-next-button")
    private WebElement buttonNext1;

    //ASSESMENT COMPONENT
    @FindBy(id = "update-class-step2-avg-test-score-percentage-checkbox")
    private WebElement ceklisAverage;

    @FindBy(id = "update-class-step2-avg-test-score-percentage-input")
    private WebElement inputAverage;

    @FindBy(id = "update-class-step2-next-button")
    private WebElement buttonNext2;

    //REVIEW
    @FindBy(id = "update-class-step3-next-button")
    private WebElement buttonNext3;

    public void menuClass() {
        waitForElementToBeVisible(menuClass);
        menuClass.click();
    }

    public void addClass() {
        waitForElementToBeVisible(buttonAddNewClass);
        buttonAddNewClass.click();
        waitForElementToBeVisible(titleClass);
        titleClass.sendKeys("Quality Assurance");
        descriptionEditor.sendKeys("QA Batch 4");
        clickAngkatan.click();
        waitForElementToBeVisible(clickAngkatan);
        selectAngkatan.click();
        clickProgramStudi.click();
        waitForElementToBeVisible(selectClassDivision);
        selectClassDivision.click();
        clickStartDate.click();
        waitForElementToBeVisible(selectStartDate);
        selectStartDate.click();
        applyDate.click();
        clickEndDate.click();
        waitForElementToBeVisible(selectEndDate);
        selectEndDate.click();
        enrollKey.sendKeys("QA04");
        waitForElementToBeVisible(buttonNext1);
        buttonNext1.click();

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
