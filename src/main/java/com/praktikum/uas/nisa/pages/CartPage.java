package com.praktikum.uas.nisa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;

public class CartPage {
    WebDriver driver;
    WebDriverWait wait;

    @FindBy(xpath = "//button[contains(text(),'Place Order')]")
    WebElement placeOrderButton;

    @FindBy(xpath = "//tbody/tr")
    List<WebElement> cartItems;

    @FindBy(id = "totalp")
    WebElement totalPrice;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public void waitForCartPage() {
        // Tunggu sampai halaman cart siap
        wait.until(ExpectedConditions.or(
                ExpectedConditions.visibilityOf(placeOrderButton),
                ExpectedConditions.textToBePresentInElementLocated(By.tagName("body"), "Cart")
        ));
    }

    public void clickPlaceOrder() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(placeOrderButton));
            placeOrderButton.click();
        } catch (Exception e) {
            // Fallback dengan JavaScript
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].click();", placeOrderButton);
        }
    }

    public int getCartItemCount() {
        try {
            // Tunggu sebentar untuk update
            Thread.sleep(1000);
            return cartItems.size();
        } catch (Exception e) {
            return 0;
        }
    }

    public void deleteFirstItem() {
        if (getCartItemCount() > 0) {
            try {
                // Cari semua delete link
                List<WebElement> deleteLinks = driver.findElements(By.xpath("//a[contains(text(),'Delete')]"));
                if (!deleteLinks.isEmpty()) {
                    WebElement firstDelete = deleteLinks.get(0);

                    // Scroll ke element
                    JavascriptExecutor js = (JavascriptExecutor) driver;
                    js.executeScript("arguments[0].scrollIntoView(true);", firstDelete);

                    // Tunggu dan klik
                    wait.until(ExpectedConditions.elementToBeClickable(firstDelete));
                    firstDelete.click();

                    // Tunggu penghapusan selesai
                    Thread.sleep(2000);

                    // Refresh cart items list
                    PageFactory.initElements(driver, this);
                }
            } catch (Exception e) {
                System.out.println("Error deleting item: " + e.getMessage());
            }
        }
    }

    public String getTotalPrice() {
        try {
            // Tunggu update total price
            Thread.sleep(1000);
            String price = totalPrice.getText().trim();
            return price.isEmpty() ? "0" : price;
        } catch (Exception e) {
            return "0";
        }
    }

    public boolean isCartEmpty() {
        try {
            // Cek apakah ada pesan cart kosong atau tidak ada item
            String pageText = driver.findElement(By.tagName("body")).getText();
            return getCartItemCount() == 0 ||
                    pageText.contains("Cart is empty") ||
                    pageText.contains("No products");
        } catch (Exception e) {
            return getCartItemCount() == 0;
        }
    }

    public void clearCart() {
        while (getCartItemCount() > 0) {
            deleteFirstItem();
            try {
                Thread.sleep(1500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}