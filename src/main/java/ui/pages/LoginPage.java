package ui.pages;

import ui.locators.LoginLocator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends LoginLocator {

    public LoginPage(WebDriver driver) {super(driver);}

    // ---------- LOGIN TEST ----------
    public void login(String email, String password) {
        waitForElementToBeVisible(textfieldUsername);
        textfieldUsername.sendKeys(email);
        textfieldPassword.sendKeys(password);
        waitForElementToBeVisible(showPassword);
        showPassword.click();
        buttonSignIn.click();
    }

    // ---------- FORGOT PASSWORD ----------
    public void forgotPassword() {

        waitForElementToBeVisible(forgotPassword);
        forgotPassword.click();

        waitForElementToBeVisible(inputForgotEmail);
        inputForgotEmail.sendKeys("arwendymelyn@dibimbing.id");

        // pindah ke iframe captcha
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(
                By.xpath("//iframe[contains(@title,'reCAPTCHA')]")));

        WebElement captcha = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.id("recaptcha-anchor")));

        captcha.click();

        // kembali ke halaman utama
        driver.switchTo().defaultContent();

        waitForElementToBeVisible(sendResetPassword);
        sendResetPassword.click();
    }

    // ---------- LOGOUT TEST ----------
    public void logout() {
        waitForElementToBeVisible(buttonProfile);
        buttonProfile.click();
        waitForElementToBeVisible(buttonSignOut);
        buttonSignOut.click();
    }


    // ---------- VERIFY LOGIN -----------
    public boolean verifuSuccessLogin() {
        waitForElementToBeVisible(buttonProfile);
        return buttonProfile.isDisplayed();
    }

    public boolean verifyFailedLogin() {
        waitForElementToBeVisible(messageError);
        return messageError.isDisplayed();
    }


    // ---------- VERIFY LOGOUT -----------
    public boolean verifuSuccessLogout() {
        waitForElementToBeVisible(textfieldUsername);
        return textfieldUsername.isDisplayed();
    }


    // ---------- VERIFY RESET PASSWORD -----------
    public boolean verifuSuccessResetPassword() {
        waitForElementToBeVisible(messageResetPassword);
        return messageResetPassword.isDisplayed();
    }
}
