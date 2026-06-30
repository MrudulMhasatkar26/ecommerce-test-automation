package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.LoginPage;
import pages.ProductsPage;
import utils.TestConfig;

/**
 * Test cases for product listing and cart functionality.
 * Covers adding items to cart, verifying cart badge count (a dynamically
 * updating element), sorting, and cart contents validation.
 */
public class ProductSearchAndCartTest extends BaseTest {

    private ProductsPage loginAndGetProductsPage() {
        LoginPage loginPage = new LoginPage(driver);
        return loginPage.login(TestConfig.VALID_USERNAME, TestConfig.VALID_PASSWORD);
    }

    @Test(description = "Adding a product to cart should update the cart badge count")
    public void testAddSingleProductToCart() {
        ProductsPage productsPage = loginAndGetProductsPage();
        productsPage.addProductToCartByName("Sauce Labs Backpack");

        Assert.assertEquals(productsPage.getCartItemCount(), 1,
                "Cart badge should show 1 item after adding a product");
    }

    @Test(description = "Adding multiple products should accumulate cart badge count correctly")
    public void testAddMultipleProductsToCart() {
        ProductsPage productsPage = loginAndGetProductsPage();
        productsPage.addProductToCartByName("Sauce Labs Backpack");
        productsPage.addProductToCartByName("Sauce Labs Bike Light");
        productsPage.addProductToCartByName("Sauce Labs Bolt T-Shirt");

        Assert.assertEquals(productsPage.getCartItemCount(), 3,
                "Cart badge should reflect total of 3 added items");
    }

    @Test(description = "Cart page should list exactly the products that were added")
    public void testCartContainsAddedProducts() {
        ProductsPage productsPage = loginAndGetProductsPage();
        productsPage.addProductToCartByName("Sauce Labs Backpack");
        productsPage.addProductToCartByName("Sauce Labs Fleece Jacket");

        CartPage cartPage = productsPage.goToCart();

        Assert.assertEquals(cartPage.getCartItemCount(), 2, "Cart should contain 2 items");
        Assert.assertTrue(cartPage.isProductInCart("Sauce Labs Backpack"), "Backpack should be in cart");
        Assert.assertTrue(cartPage.isProductInCart("Sauce Labs Fleece Jacket"), "Fleece Jacket should be in cart");
    }

    @Test(description = "Sorting products by Price (low to high) should not error and dropdown should apply")
    public void testSortProductsByPriceLowToHigh() {
        ProductsPage productsPage = loginAndGetProductsPage();
        int initialCount = productsPage.getProductCount();

        productsPage.sortBy("Price (low to high)");

        Assert.assertEquals(productsPage.getProductCount(), initialCount,
                "Product count should remain unchanged after sorting");
    }
}
