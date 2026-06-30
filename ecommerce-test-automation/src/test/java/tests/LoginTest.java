package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProductsPage;
import utils.TestConfig;

/**
 * Test cases for the login module.
 * Covers valid login, invalid credentials, and locked-out user -
 * including assertions against the dynamically rendered error banner.
 */
public class LoginTest extends BaseTest {

    @Test(description = "Valid credentials should log the user in and land on Products page")
    public void testValidLogin() {
        LoginPage loginPage = new LoginPage(driver);
        ProductsPage productsPage = loginPage.login(TestConfig.VALID_USERNAME, TestConfig.VALID_PASSWORD);

        Assert.assertEquals(productsPage.getPageTitle(), "Products",
                "Expected to land on Products page after valid login");
    }

    @Test(description = "Invalid password should show an error message and keep user on login page")
    public void testInvalidPassword() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(TestConfig.VALID_USERNAME, TestConfig.INVALID_PASSWORD);

        Assert.assertTrue(loginPage.isErrorDisplayed(), "Expected an error message for invalid password");
        Assert.assertTrue(loginPage.getErrorMessage().contains("do not match"),
                "Error message should indicate username/password mismatch");
    }

    @Test(description = "Locked out user should be blocked from login with a clear error")
    public void testLockedOutUser() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(TestConfig.LOCKED_OUT_USERNAME, TestConfig.VALID_PASSWORD);

        Assert.assertTrue(loginPage.isErrorDisplayed(), "Expected an error message for locked out user");
        Assert.assertTrue(loginPage.getErrorMessage().contains("locked out"),
                "Error message should indicate the user is locked out");
    }

    @Test(description = "Empty credentials should show a required-field error")
    public void testEmptyCredentials() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickLogin();

        Assert.assertTrue(loginPage.isErrorDisplayed(), "Expected an error message when fields are empty");
    }
}
