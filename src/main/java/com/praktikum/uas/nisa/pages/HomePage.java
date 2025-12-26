package com.praktikum.uas.nisa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;

public class HomePage {
    WebDriver driver;
    WebDriverWait wait;

    // Navigation elements
    @FindBy(id = "login2")
    WebElement loginLink;

    @FindBy(id = "signin2")
    WebElement signupLink;

    @FindBy(id = "cartur")
    WebElement cartLink;

    @FindBy(id = "logout2")
    WebElement logoutLink;

    @FindBy(id = "nameofuser")
    WebElement welcomeUser;

    // Modal close buttons
    @FindBy(xpath = "//div[@id='logInModal']//button[text()='Close']")
    WebElement loginModalClose;

    @FindBy(xpath = "//div[@id='signInModal']//button[text()='Close']")
    WebElement signupModalClose;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    // Method yang lebih robust untuk click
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

    public void clickLogin() {
        safeClick(loginLink);
        waitForModal("login");
    }

    public void clickSignup() {
        safeClick(signupLink);
        waitForModal("signup");
    }

    public void clickCart() {
        safeClick(cartLink);
    }

    public void clickLogout() {
        if (isLogoutDisplayed()) {
            safeClick(logoutLink);
            waitForSeconds(2);
        }
    }

    public void closeLoginModal() {
        if (loginModalClose.isDisplayed()) {
            safeClick(loginModalClose);
            waitForSeconds(1);
        }
    }

    public void closeSignupModal() {
        if (signupModalClose.isDisplayed()) {
            safeClick(signupModalClose);
            waitForSeconds(1);
        }
    }

    public void selectProduct(String productName) {
        // Dynamic locator for product selection
        String productXpath = String.format("//a[contains(text(),'%s')]", productName);
        WebElement product = driver.findElement(By.xpath(productXpath));
        safeClick(product);
    }

    public String getWelcomeMessage() {
        try {
            wait.until(ExpectedConditions.visibilityOf(welcomeUser));
            return welcomeUser.getText();
        } catch (Exception e) {
            return "";
        }
    }

    public boolean isUserLoggedIn() {
        try {
            return welcomeUser.isDisplayed() && welcomeUser.getText().contains("Welcome");
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isLogoutDisplayed() {
        try {
            return logoutLink.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    private void waitForModal(String modalType) {
        try {
            waitForSeconds(1);
            if (modalType.equals("login")) {
                wait.until(ExpectedConditions.attributeContains(loginLink, "class", "show"));
            } else {
                wait.until(ExpectedConditions.attributeContains(signupLink, "class", "show"));
            }
        } catch (Exception e) {
            // Continue even if modal check fails
        }
    }

    private void waitForSeconds(int seconds) {
        try {
            Thread.sleep(seconds * 1000L);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}