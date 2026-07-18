package ui.locators;

import ui.core.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginLocator extends BasePage {

    public LoginLocator(WebDriver driver) {
        super(driver);
    }

    //---------- FORM LOGIN ----------
    @FindBy(id = "input-username-or-email")
    protected WebElement textfieldUsername;

    @FindBy(id = "input-password")
    protected WebElement textfieldPassword;

    @FindBy(id = "field-password-right-element")
    protected WebElement showPassword;

    @FindBy(id = "checkbox-remember-me")
    protected WebElement checkboxRememberMe;

    @FindBy(id = "button-sign-in")
    protected WebElement buttonSignIn;


    //---------- FORM FORGOT PASSWORD ----------
    @FindBy(id = "button-forgot-password")
    protected WebElement forgotPassword;

    @FindBy(id = "input-email")
    protected WebElement inputForgotEmail;

    @FindBy(id = "recaptcha-anchor")
    protected WebElement checkboxCaptcha;

    @FindBy(id = "button-send-reset-password-email")
    protected WebElement sendResetPassword;


    // ---------- NOTIFICATION RESET PASSWORD ----------
    @FindBy(id = "toast-1-title")
    protected WebElement messageResetPassword;


    //---------- PROFILE ----------
    @FindBy(id = "menu-button-layout-desktop-menu-settings")
    protected WebElement buttonProfile;

    @FindBy(xpath = "//button[normalize-space()='Sign out']")
    protected WebElement buttonSignOut;


    //---------- MESSAGE ERROR ----------
    @FindBy(xpath = "//p[text()='wrong username or password']")
    protected WebElement messageError;
}
