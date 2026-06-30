package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.CheckoutPage;
import pages.LoginPage;
import pages.ProductsPage;
import utils.TestConfig;

/**
 * End-to-end checkout flow tests - login -> add to cart -> checkout ->
 * order confirmation. Validates the complete customer journey rather
 * than testing modules in isolation.
 */
public class CheckoutTest extends BaseTest {

    @Test(description = "Complete end-to-end checkout journey should reach order confirmation")
    public void testEndToEndCheckoutFlow() {
        LoginPage loginPage = new LoginPage(driver);
        ProductsPage productsPage = loginPage.login(TestConfig.VALID_USERNAME, TestConfig.VALID_PASSWORD);

        productsPage.addProductToCartByName("Sauce Labs Backpack");
        productsPage.addProductToCartByName("Sauce Labs Bike Light");

        CartPage cartPage = productsPage.goToCart();
        Assert.assertEquals(cartPage.getCartItemCount(), 2, "Cart should contain 2 items before checkout");

        CheckoutPage checkoutPage = cartPage.proceedToCheckout();
        checkoutPage.fillCustomerInfo("Mrudul", "Mhasatkar", "411001");
        checkoutPage.clickContinue();

        Assert.assertTrue(checkoutPage.getOrderTotal().contains("Total"),
                "Order overview should display the order total");

        checkoutPage.finishOrder();

        Assert.assertEquals(checkoutPage.getCompletionMessage(), "Thank you for your order!",
                "Order completion message should confirm successful checkout");
    }

    @Test(description = "Checkout should block progress and show an error when required fields are missing")
    public void testCheckoutWithMissingRequiredFields() {
        LoginPage loginPage = new LoginPage(driver);
        ProductsPage productsPage = loginPage.login(TestConfig.VALID_USERNAME, TestConfig.VALID_PASSWORD);

        productsPage.addProductToCartByName("Sauce Labs Backpack");
        CartPage cartPage = productsPage.goToCart();
        CheckoutPage checkoutPage = cartPage.proceedToCheckout();

        // Leave fields empty and try to continue
        checkoutPage.clickContinue();

        Assert.assertTrue(checkoutPage.isErrorDisplayed(),
                "Expected a validation error when required checkout fields are empty");
    }
}
