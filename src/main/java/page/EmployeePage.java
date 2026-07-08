package page;

import core.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class EmployeePage extends BasePage {

    public EmployeePage(WebDriver driver) {super(driver);}

    //HALAMAN AWAL EMPLOYEE
    @FindBy(id = "button-add-employee")
    private WebElement buttonAddEmployee;

    @FindBy(id = "button-detail-employee-0")
    private WebElement buttonDetailEmployee;

    @FindBy(id = "input-admin-employee-search")
    private WebElement buttonSearh;

    @FindBy(xpath = "//input[@placeholder='Search name, e-mail, phone...']")
    private WebElement inputSearchBar;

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

    @FindBy(xpath = "//option[contains(text(),'Bisnis')]")
    private WebElement selectDivision;

    @FindBy(id = "employeeRole")
    private WebElement inputEmployeeRole;

    public void addEmployee() {
        waitForElementToBeVisible(inputEmployeeName);
        inputEmployeeName.sendKeys("Fachrul");
        inputEmployeeId.sendKeys("12345");
        inputEmail.sendKeys("fachrul@gmail.com");
        inputPhoneNumber.sendKeys("089712223301");
        clickDivision.click();
        selectDivision.click();
        inputEmployeeRole.sendKeys("Member");
    }
}
