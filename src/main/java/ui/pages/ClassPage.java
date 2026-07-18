package ui.pages;

import ui.locators.ClassLocator;
import org.openqa.selenium.WebDriver;

public class ClassPage extends ClassLocator {

    public ClassPage(WebDriver driver) { super(driver);}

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
        buttonAngkatan.click();
        waitForElementToBeVisible(buttonAngkatan);
        selectAngkatan.click();
        buttonProgramStudi.click();
        waitForElementToBeVisible(selectClassProgram);
        selectClassProgram.click();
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
        ceklisAverage.click();
        inputAverage.sendKeys("100");
        waitForElementToBeVisible(buttonNext2);
        buttonNext2.click();
        waitForElementToBeVisible(buttonNext3);
        buttonNext3.click();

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
