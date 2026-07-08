package page;

import core.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(id = "input-username-or-email")
    private WebElement textfieldUsername;

    @FindBy(id = "input-password")
    private WebElement textfieldPassword;

    @FindBy(id = "button-sign-in")
    private WebElement buttonSignIn;

    //PROFILE
    @FindBy(id = "menu-button-layout-desktop-menu-settings")
    private WebElement buttonProfile;

    //MESSAGE ERROR
    @FindBy(xpath = "//p[text()='wrong username or password']")
    private WebElement messageError;

    public void login(String email, String password) {
        waitForElementToBeVisible(textfieldUsername);
        textfieldUsername.sendKeys(email);
        textfieldPassword.sendKeys(password);
        buttonSignIn.click();
    }

    public boolean verifuSuccessLogin() {
        waitForElementToBeVisible(buttonProfile);
        return buttonProfile.isDisplayed();
    }

    public boolean verifyFailedLogin() {
        waitForElementToBeVisible(messageError);
        return messageError.isDisplayed();
    }
}
