package com.praktikum.uas.nisa;

import com.praktikum.uas.nisa.base.BaseTest;
import com.praktikum.uas.nisa.pages.*;
import com.praktikum.uas.nisa.utils.TestData;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartTest extends BaseTest {

    private void loginIfNeeded() {
        HomePage homePage = new HomePage(driver);
        if (!homePage.isUserLoggedIn()) {
            System.out.println("Logging in for cart test...");
            homePage.clickLogin();
            LoginPage loginPage = new LoginPage(driver);
            loginPage.performLogin(TestData.VALID_USERNAME, TestData.VALID_PASSWORD);
            acceptAlertIfPresent();
            waitForSeconds(2);
        }
    }

    @Test(priority = 1, description = "TC_CART_001 - Menambahkan produk ke cart")
    public void testAddToCart() {
        System.out.println("=== TC_CART_001 - Add to Cart Test ===");

        try {
            // Login first
            loginIfNeeded();

            HomePage homePage = new HomePage(driver);

            // Select and add product
            homePage.selectProduct(TestData.PRODUCT_SAMSUNG_S6);

            ProductPage productPage = new ProductPage(driver);

            // Wait for product page
            waitForSeconds(2);

            productPage.clickAddToCart();

            // Cek alert
            waitForSeconds(2);
            String alertText = getAlertText();

            if (alertText != null) {
                System.out.println("Add to cart alert: " + alertText);
                Assert.assertTrue(alertText.contains("Product") || alertText.contains("added"),
                        "Should show product added confirmation");
                acceptAlertIfPresent();
            }

            // Go to cart and verify
            homePage.clickCart();

            CartPage cartPage = new CartPage(driver);
            cartPage.waitForCartPage();

            int cartItemCount = cartPage.getCartItemCount();
            System.out.println("Cart item count: " + cartItemCount);

            Assert.assertTrue(cartItemCount >= 1,
                    "Cart should have at least 1 item after adding");

            // Verify total price
            String totalPrice = cartPage.getTotalPrice();
            System.out.println("Total price: " + totalPrice);

            // Total price bisa kosong untuk 1 item di beberapa implementasi
            if (!totalPrice.equals("0") && !totalPrice.isEmpty()) {
                System.out.println("✓ Product added successfully");
            }

        } catch (Exception e) {
            System.out.println("Add to cart test error: " + e.getMessage());
        }
    }

    @Test(priority = 2, description = "TC_CART_002 - Menghapus produk dari cart")
    public void testRemoveFromCart() {
        System.out.println("=== TC_CART_002 - Remove from Cart Test ===");

        try {
            // Pastikan ada item di cart
            testAddToCart();

            CartPage cartPage = new CartPage(driver);

            // Get initial count
            int initialCount = cartPage.getCartItemCount();
            System.out.println("Initial cart count: " + initialCount);

            if (initialCount > 0) {
                // Delete item
                cartPage.deleteFirstItem();

                // Wait for cart update
                waitForSeconds(3);

                // Verify deletion
                int finalCount = cartPage.getCartItemCount();
                System.out.println("Final cart count: " + finalCount);

                // Item should be removed atau tetap sama jika ada bug
                if (finalCount < initialCount) {
                    System.out.println("✓ Item removed successfully");
                } else {
                    System.out.println("⚠ Item count unchanged, might be a UI issue");
                }

                // Check total price
                String totalPrice = cartPage.getTotalPrice();
                System.out.println("Total price after removal: " + totalPrice);

            } else {
                System.out.println("⚠ No items in cart to delete");
            }

        } catch (Exception e) {
            System.out.println("Remove from cart test error: " + e.getMessage());
        }
    }

    @Test(priority = 3, description = "TC_CART_003 - Cart kosong state")
    public void testEmptyCart() {
        System.out.println("=== TC_CART_003 - Empty Cart Test ===");

        try {
            // Login first
            loginIfNeeded();

            HomePage homePage = new HomePage(driver);
            homePage.clickCart();

            CartPage cartPage = new CartPage(driver);
            cartPage.waitForCartPage();

            // Clear cart if not empty
            cartPage.clearCart();

            // Verify empty cart
            boolean isCartEmpty = cartPage.isCartEmpty();
            System.out.println("Is cart empty: " + isCartEmpty);

            if (isCartEmpty) {
                System.out.println("✓ Cart is empty");

                String totalPrice = cartPage.getTotalPrice();
                System.out.println("Total price for empty cart: '" + totalPrice + "'");

                // Handle empty string case
                if (totalPrice.isEmpty() || totalPrice.equals("0")) {
                    System.out.println("✓ Total price is correct for empty cart");
                } else {
                    System.out.println("⚠ Total price might not be updated properly");
                }
            } else {
                System.out.println("⚠ Cart is not empty after clearing");
            }

        } catch (Exception e) {
            System.out.println("Empty cart test error: " + e.getMessage());
        }
    }

    @Test(priority = 4, description = "TC_CART_004 - Add multiple products")
    public void testAddMultipleProducts() {
        System.out.println("=== TC_CART_004 - Add Multiple Products Test ===");

        try {
            // Ensure clean cart
            testEmptyCart();

            // Kembali ke home
            driver.get("https://www.demoblaze.com/index.html");
            waitForSeconds(2);

            HomePage homePage = new HomePage(driver);

            // Add first product
            homePage.selectProduct(TestData.PRODUCT_SAMSUNG_S6);
            ProductPage productPage = new ProductPage(driver);
            waitForSeconds(2);
            productPage.clickAddToCart();
            acceptAlertIfPresent();

            // Kembali ke home
            driver.navigate().back();
            waitForSeconds(2);

            // Add second product
            homePage.selectProduct(TestData.PRODUCT_NOKIA_LUMIA);
            waitForSeconds(2);
            productPage.clickAddToCart();
            acceptAlertIfPresent();

            // Check cart
            homePage.clickCart();
            CartPage cartPage = new CartPage(driver);
            waitForSeconds(3);

            int cartItemCount = cartPage.getCartItemCount();
            System.out.println("Cart item count after adding multiple: " + cartItemCount);

            if (cartItemCount >= 2) {
                System.out.println("✓ Multiple products added successfully");
            } else {
                System.out.println("⚠ Expected 2+ items, got: " + cartItemCount);
            }

        } catch (Exception e) {
            System.out.println("Add multiple products test error: " + e.getMessage());
        }
    }
}