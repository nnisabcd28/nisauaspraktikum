package com.praktikum.uas.nisa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class SignupPage {
    WebDriver driver;
    WebDriverWait wait;

    @FindBy(id = "sign-username")
    WebElement usernameField;

    @FindBy(id = "sign-password")
    WebElement passwordField;

    @FindBy(xpath = "//button[contains(text(),'Sign up') and @onclick='register()']")
    WebElement signupButton;

    @FindBy(xpath = "//div[@id='signInModal']//button[contains(text(),'Close')]")
    WebElement closeButton;

    public SignupPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public void waitForModal() {
        wait.until(ExpectedConditions.visibilityOf(usernameField));
    }

    public void enterUsername(String username) {
        usernameField.clear();
        usernameField.sendKeys(username);
    }

    public void enterPassword(String password) {
        passwordField.clear();
        passwordField.sendKeys(password);
    }

    public void clickSignupButton() {
        signupButton.click();
    }

    public void closeModal() {
        closeButton.click();
    }

    // Complete signup flow
    public void performSignup(String username, String password) {
        waitForModal();
        enterUsername(username);
        enterPassword(password);
        clickSignupButton();
    }
}