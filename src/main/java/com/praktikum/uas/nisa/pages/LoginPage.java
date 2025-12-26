package com.praktikum.uas.nisa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import org.openqa.selenium.JavascriptExecutor;

public class LoginPage {
    WebDriver driver;
    WebDriverWait wait;

    @FindBy(id = "loginusername")
    WebElement usernameField;

    @FindBy(id = "loginpassword")
    WebElement passwordField;

    @FindBy(xpath = "//button[contains(text(),'Log in') and @onclick='logIn()']")
    WebElement loginButton;

    @FindBy(xpath = "//div[@id='logInModal']//button[contains(text(),'Close')]")
    WebElement closeButton;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public void waitForModal() {
        wait.until(ExpectedConditions.visibilityOf(usernameField));
        // Tunggu sebentar untuk memastikan modal fully loaded
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private void safeSendKeys(WebElement element, String text) {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(element));
            element.clear();
            element.sendKeys(text);
        } catch (Exception e) {
            // Fallback dengan JavaScript
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].value = '';", element);
            element.sendKeys(text);
        }
    }

    private void safeClick(WebElement element) {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(element));
            element.click();
        } catch (Exception e) {
            // Fallback dengan JavaScript click
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].click();", element);
        }
    }

    public void enterUsername(String username) {
        safeSendKeys(usernameField, username);
    }

    public void enterPassword(String password) {
        safeSendKeys(passwordField, password);
    }

    public void clickLoginButton() {
        safeClick(loginButton);
    }

    public void closeModal() {
        safeClick(closeButton);
        // Tunggu modal tertutup
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    // Complete login flow
    public boolean performLogin(String username, String password) {
        try {
            waitForModal();
            enterUsername(username);
            enterPassword(password);
            clickLoginButton();
            return true;
        } catch (Exception e) {
            System.out.println("Error during login: " + e.getMessage());
            return false;
        }
    }
}