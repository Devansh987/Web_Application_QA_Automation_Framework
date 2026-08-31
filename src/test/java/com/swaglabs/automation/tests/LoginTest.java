package com.swaglabs.automation.tests;

import com.swaglabs.automation.base.BaseTest;
import com.swaglabs.automation.pages.InventoryPage;
import com.swaglabs.automation.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test(groups = {"smoke", "regression"})
    public void testValidLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginAs("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(driver);
        Assert.assertTrue(inventoryPage.isPageLoaded(), "Inventory page is not loaded");
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory"), "URL does not contain inventory");
    }

    @Test(groups = {"regression"})
    public void testLockedOutUser() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginAs("locked_out_user", "secret_sauce");

        Assert.assertTrue(loginPage.getErrorMessage().contains("locked out"), "Error message does not contain locked out");
    }

    @Test(groups = {"regression"})
    public void testInvalidPassword() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginAs("standard_user", "wrong_password");

        Assert.assertTrue(loginPage.getErrorMessage().contains("Username and password do not match"), "Incorrect error message");
    }

    @Test(groups = {"regression"})
    public void testInvalidUsername() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginAs("invalid_user", "secret_sauce");

        Assert.assertTrue(loginPage.getErrorMessage().contains("Username and password do not match"), "Incorrect error message");
    }

    @Test(groups = {"regression"})
    public void testEmptyUsername() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();

        Assert.assertTrue(loginPage.getErrorMessage().contains("Username is required"), "Incorrect error message");
    }

    @Test(groups = {"regression"})
    public void testEmptyPassword() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("standard_user");
        loginPage.clickLogin();

        Assert.assertTrue(loginPage.getErrorMessage().contains("Password is required"), "Incorrect error message");
    }

    @Test(groups = {"regression"})
    public void testBothFieldsEmpty() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickLogin();

        Assert.assertTrue(loginPage.getErrorMessage().contains("Username is required"), "Incorrect error message");
    }

    @Test(groups = {"smoke", "regression"})
    public void testSuccessfulLoginRedirectsToInventory() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginAs("standard_user", "secret_sauce");

        Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"), "URL does not contain inventory.html");
        InventoryPage inventoryPage = new InventoryPage(driver);
        Assert.assertEquals(inventoryPage.getPageTitle(), "Products", "Page title is incorrect");
    }

    @Test(groups = {"regression"})
    public void testErrorMessageDismiss() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.clickLogin();
        
        Assert.assertTrue(loginPage.isErrorDisplayed(), "Error should be displayed");
        Assert.assertNotNull(loginPage.getErrorMessage(), "Error message element does not exist");
    }
}
