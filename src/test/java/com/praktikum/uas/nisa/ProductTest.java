package com.praktikum.uas.nisa;

import com.praktikum.uas.nisa.base.BaseTest;
import com.praktikum.uas.nisa.pages.HomePage;
import com.praktikum.uas.nisa.pages.ProductPage;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.praktikum.uas.nisa.utils.TestData;

public class ProductTest extends BaseTest {

    @Test(priority = 1, description = "TC_PRODUCT_001 - Menampilkan daftar produk di homepage")
    public void testViewProductList() {
        System.out.println("Running TC_PRODUCT_001 - View Product List Test");

        HomePage homePage = new HomePage(driver);

        // Verify homepage loads correctly
        String pageTitle = driver.getTitle();
        System.out.println("Page title: " + pageTitle);

        Assert.assertTrue(pageTitle.contains("STORE"),
                "Title harus mengandung 'STORE'");

        // Check if page contains product elements
        String pageSource = driver.getPageSource();

        Assert.assertTrue(pageSource.contains("CATEGORIES"),
                "Kategori harus ditampilkan");

        // Check for product images
        Assert.assertTrue(pageSource.contains("img") ||
                        pageSource.contains("image") ||
                        pageSource.contains("Samsung"),
                "Produk harus memiliki gambar");
    }

    @Test(priority = 2, description = "TC_PRODUCT_002 - View product details")
    public void testProductDetails() {
        System.out.println("Running TC_PRODUCT_002 - Product Details Test");

        HomePage homePage = new HomePage(driver);

        // Select a product
        homePage.selectProduct(TestData.PRODUCT_SAMSUNG_S6);

        ProductPage productPage = new ProductPage(driver);

        // Wait for product page to load
        waitForSeconds(2);

        // Verify product details page
        boolean isProductPageDisplayed = productPage.isProductPageDisplayed();
        System.out.println("Is product page displayed: " + isProductPageDisplayed);

        Assert.assertTrue(isProductPageDisplayed,
                "Halaman detail produk harus tampil");

        String productName = productPage.getProductName();
        System.out.println("Product name: " + productName);

        Assert.assertNotNull(productName, "Nama produk harus ada");
        Assert.assertFalse(productName.isEmpty(), "Nama produk tidak boleh kosong");
        Assert.assertTrue(productName.contains("Samsung") || productName.contains("s6"),
                "Nama produk harus sesuai");

        String productPrice = productPage.getProductPrice();
        System.out.println("Product price: " + productPrice);

        Assert.assertNotNull(productPrice, "Harga produk harus ada");
        Assert.assertTrue(productPrice.contains("$") || productPrice.contains("USD"),
                "Harga harus dalam format mata uang");
    }

    @Test(priority = 3, description = "TC_PRODUCT_003 - Navigasi antar produk")
    public void testProductNavigation() {
        System.out.println("Running TC_PRODUCT_003 - Product Navigation Test");

        HomePage homePage = new HomePage(driver);
        ProductPage productPage = new ProductPage(driver);

        // Navigate to first product
        homePage.selectProduct(TestData.PRODUCT_SAMSUNG_S6);

        // Wait and get first product details
        waitForSeconds(2);

        String firstProductName = productPage.getProductName();
        System.out.println("First product: " + firstProductName);

        // Go back to home
        driver.navigate().back();

        // Wait for home page
        waitForSeconds(2);

        // Navigate to second product
        homePage.selectProduct(TestData.PRODUCT_NOKIA_LUMIA);

        // Wait and get second product details
        waitForSeconds(2);

        String secondProductName = productPage.getProductName();
        System.out.println("Second product: " + secondProductName);

        // Verify different products
        Assert.assertNotEquals(firstProductName, secondProductName,
                "Produk yang berbeda harus memiliki nama yang berbeda");

        // Both should be valid product pages
        Assert.assertTrue(productPage.isProductPageDisplayed(),
                "Halaman produk harus tetap ditampilkan setelah navigasi");
    }
}