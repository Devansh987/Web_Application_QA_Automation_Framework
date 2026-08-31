package com.swaglabs.automation.tests;

import com.swaglabs.automation.base.BaseTest;
import com.swaglabs.automation.pages.CartPage;
import com.swaglabs.automation.pages.CheckoutCompletePage;
import com.swaglabs.automation.pages.CheckoutStepOnePage;
import com.swaglabs.automation.pages.CheckoutStepTwoPage;
import com.swaglabs.automation.pages.InventoryPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class EndToEndTest extends BaseTest {

    @Test(groups = {"smoke", "regression"})
    public void testCompletePurchaseFlow() {
        loginAsStandardUser();

        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.addProductToCart("Sauce Labs Backpack");
        inventoryPage.addProductToCart("Sauce Labs Bike Light");
        inventoryPage.goToCart();

        CartPage cartPage = new CartPage(driver);
        Assert.assertTrue(cartPage.getCartItemNames().contains("Sauce Labs Backpack"), "Item missing in cart");
        Assert.assertTrue(cartPage.getCartItemNames().contains("Sauce Labs Bike Light"), "Item missing in cart");
        cartPage.proceedToCheckout();

        CheckoutStepOnePage stepOne = new CheckoutStepOnePage(driver);
        stepOne.fillInformation("Jane", "Doe", "90210");
        stepOne.clickContinueNavigate();

        CheckoutStepTwoPage stepTwo = new CheckoutStepTwoPage(driver);
        Assert.assertTrue(stepTwo.isPageLoaded(), "Overview page not loaded");
        stepTwo.clickFinish();

        CheckoutCompletePage completePage = new CheckoutCompletePage(driver);
        Assert.assertTrue(completePage.isOrderComplete(), "Order is not complete");
        completePage.clickBackHome();

        Assert.assertTrue(inventoryPage.isPageLoaded(), "Inventory page not loaded after returning home");
    }

    @Test(groups = {"regression"})
    public void testAddAndRemoveFromCartFlow() {
        loginAsStandardUser();

        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.addProductToCart("Sauce Labs Fleece Jacket");
        inventoryPage.goToCart();

        CartPage cartPage = new CartPage(driver);
        cartPage.removeItem("Sauce Labs Fleece Jacket");
        Assert.assertTrue(cartPage.isCartEmpty(), "Cart is not empty");
        
        cartPage.continueShopping();
        Assert.assertTrue(inventoryPage.isPageLoaded(), "Did not return to inventory page");
    }
}
