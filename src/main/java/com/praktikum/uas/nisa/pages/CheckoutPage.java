package com.praktikum.uas.nisa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class CheckoutPage {
    WebDriver driver;
    WebDriverWait wait;

    // Form fields
    @FindBy(id = "name")
    WebElement nameField;

    @FindBy(id = "country")
    WebElement countryField;

    @FindBy(id = "city")
    WebElement cityField;

    @FindBy(id = "card")
    WebElement creditCardField;

    @FindBy(id = "month")
    WebElement monthField;

    @FindBy(id = "year")
    WebElement yearField;

    // Buttons
    @FindBy(xpath = "//button[contains(text(),'Purchase')]")
    WebElement purchaseButton;

    @FindBy(xpath = "//button[contains(text(),'OK')]")
    WebElement okButton;

    // Success message
    @FindBy(xpath = "//h2[contains(text(),'Thank you')]")
    WebElement thankYouMessage;

    @FindBy(xpath = "//p[@class='lead text-muted ']")
    WebElement orderDetails;

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public void waitForCheckoutModal() {
        wait.until(ExpectedConditions.visibilityOf(nameField));
    }

    public void enterName(String name) {
        nameField.clear();
        nameField.sendKeys(name);
    }

    public void enterCountry(String country) {
        countryField.clear();
        countryField.sendKeys(country);
    }

    public void enterCity(String city) {
        cityField.clear();
        cityField.sendKeys(city);
    }

    public void enterCreditCard(String card) {
        creditCardField.clear();
        creditCardField.sendKeys(card);
    }

    public void enterMonth(String month) {
        monthField.clear();
        monthField.sendKeys(month);
    }

    public void enterYear(String year) {
        yearField.clear();
        yearField.sendKeys(year);
    }

    public void clickPurchase() {
        purchaseButton.click();
    }

    public void clickOK() {
        okButton.click();
    }

    public boolean isThankYouMessageDisplayed() {
        try {
            return thankYouMessage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getOrderDetails() {
        try {
            return orderDetails.getText();
        } catch (Exception e) {
            return "";
        }
    }

    // Complete checkout flow
    public void completeCheckout(String name, String country, String city,
                                 String card, String month, String year) {
        waitForCheckoutModal();
        enterName(name);
        enterCountry(country);
        enterCity(city);
        enterCreditCard(card);
        enterMonth(month);
        enterYear(year);
        clickPurchase();
    }
}