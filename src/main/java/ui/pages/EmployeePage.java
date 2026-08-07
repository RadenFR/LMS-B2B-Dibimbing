package ui.pages;

import ui.locators.EmployeeLocator;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class EmployeePage extends EmployeeLocator {

    public EmployeePage(WebDriver driver) {super(driver);}

    public void menuEmployee() {
        waitForElementToBeVisible(menuEmployee);
        menuEmployee.click();
        waitForElementToBeVisible(buttonDetailEmployee);
    }

    public void addEmployee(String name,
                            String employeeId,
                            String employeeEmail,
                            String employeePhoneNumber,
                            String employeeRole) {
        waitForElementToBeVisible(buttonAddEmployee);
        buttonAddEmployee.click();
        inputEmployeeName.sendKeys(name);
        inputEmployeeId.sendKeys(employeeId);
        inputEmail.sendKeys(employeeEmail);
        inputPhoneNumber.sendKeys(employeePhoneNumber);
        clickDivision.click();
        wait.until(ExpectedConditions.visibilityOf(selectDivision));
        selectDivision.click();
        inputEmployeeRole.sendKeys(employeeRole);
        waitForElementToBeVisible(buttonSubmitEmployee);
        buttonSubmitEmployee.click();
    }

    public void searhEmployee(String searchBar) {
        waitForElementToBeVisible(menuEmployee);
        menuEmployee.click();
        waitForElementToBeVisible(inputSearchBar);
        inputSearchBar.sendKeys(searchBar);
    }

    public void updateEmployee(String updateNameEmployee,
                               String updateEmployeeId,
                               String updateEmployeeEmail,
                               String updateEmployeePhoneNumber,
                               String updateEmployeeRole,
                               String updateBirtDate,
                               String updateAddress,
                               String updateNik,
                               String updateNpwp) {
        waitForElementToBeVisible(buttonDetailEmployee);
        buttonDetailEmployee.click();
        waitForElementToBeVisible(buttonEditEmployee);
        buttonEditEmployee.click();
        waitForElementToBeVisible(editEmployeeName);
        editEmployeeName.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        editEmployeeName.sendKeys(Keys.DELETE);
        editEmployeeName.sendKeys(updateNameEmployee);
        editEmployeeID.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        editEmployeeID.sendKeys(Keys.DELETE);
        editEmployeeID.sendKeys(updateEmployeeId);
        editEmployeeEmail.sendKeys(Keys.chord(Keys.CONTROL,"a"));
        editEmployeeEmail.sendKeys(Keys.DELETE);
        editEmployeeEmail.sendKeys(updateEmployeeEmail);
        editEmployeePhoneNumber.sendKeys(Keys.chord(Keys.CONTROL,"a"));
        editEmployeePhoneNumber.sendKeys(Keys.DELETE);
        editEmployeePhoneNumber.sendKeys(updateEmployeePhoneNumber);
        editEmployeeDivision.click();
        selectEditEmployeeDivision.click();
        editEmployeeRole.sendKeys(Keys.chord(Keys.CONTROL,"a"));
        editEmployeeRole.sendKeys(Keys.DELETE);
        editEmployeeRole.sendKeys(updateEmployeeRole);
        editAddress.sendKeys(updateAddress);
        editNik.sendKeys(updateNik);
        editNpwp.sendKeys(updateNpwp);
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
    public void addProgramStudi(String nameProgram,
                                String descriptionProgram) {
        waitForElementToBeVisible(tabProgram);
        tabProgram.click();
        waitForElementToBeVisible(addProgramStudi);
        addProgramStudi.click();
        waitForElementToBeVisible(nameProgramStudi);
        nameProgramStudi.sendKeys(nameProgram);
        descriptionProgramStudi.sendKeys(descriptionProgram);
        confrimProgram.click();
    }

    public void editProgramStudi(String searchProgram,
                                 String editNameProgram,
                                 String editDescriptionProgram) {
        waitForElementToBeVisible(tabProgram);
        tabProgram.click();
        wait.until(ExpectedConditions.elementToBeClickable(inputSearchBarProgram));
        inputSearchBarProgram.click();
        inputSearchBarProgram.sendKeys(searchProgram);
        wait.until(ExpectedConditions.elementToBeClickable(detailProgram));
        detailProgram.click();
        waitForElementToBeVisible(editProgram);
        editProgram.click();
        waitForElementToBeVisible(nameProgramStudi);
        nameProgramStudi.sendKeys(Keys.chord(Keys.CONTROL,"a"));
        nameProgramStudi.sendKeys(Keys.DELETE);
        nameProgramStudi.sendKeys(editNameProgram);
        descriptionProgramStudi.sendKeys(Keys.chord(Keys.CONTROL,"a"));
        descriptionProgramStudi.sendKeys(Keys.DELETE);
        descriptionProgramStudi.sendKeys(editDescriptionProgram);
        confrimEditProgram.click();
    }

    public void deleteProgramStudi(String searhProgram) {
        waitForElementToBeVisible(tabProgram);
        tabProgram.click();
        waitForElementToBeVisible(inputSearchBarProgram);
        inputSearchBarProgram.click();
        inputSearchBarProgram.sendKeys(searhProgram);
        wait.until(ExpectedConditions.elementToBeClickable(detailProgram));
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

    public boolean verifyMessageEmail() {
        waitForElementToBeVisible(messageFailedEmail);
        return messageFailedEmail.isDisplayed();
    }

    public boolean verifyFailedDeleteProgram() {
        waitForElementToBeVisible(messageFailedDeleteProgram);
        return messageFailedDeleteProgram.isDisplayed();
    }



    // -------
    public String getDescriptionValidationMessage() {
        return descriptionProgramStudi.getAttribute("validationMessage");
    }
}
