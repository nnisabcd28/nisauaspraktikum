package com.praktikum.uas.nisa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductPage {
    WebDriver driver;

    @FindBy(xpath = "//h2[@class='name']")
    WebElement productName;

    @FindBy(xpath = "//h3[@class='price-container']")
    WebElement productPrice;

    @FindBy(xpath = "//a[contains(text(),'Add to cart')]")
    WebElement addToCartButton;

    @FindBy(id = "more-information")
    WebElement productDescription;

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public String getProductName() {
        return productName.getText();
    }

    public String getProductPrice() {
        return productPrice.getText();
    }

    public void clickAddToCart() {
        addToCartButton.click();
    }

    public boolean isProductPageDisplayed() {
        return productName.isDisplayed() && addToCartButton.isDisplayed();
    }
}