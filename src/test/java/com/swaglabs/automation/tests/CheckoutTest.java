package com.swaglabs.automation.tests;

import com.swaglabs.automation.base.BaseTest;
import com.swaglabs.automation.pages.CartPage;
import com.swaglabs.automation.pages.CheckoutCompletePage;
import com.swaglabs.automation.pages.CheckoutStepOnePage;
import com.swaglabs.automation.pages.CheckoutStepTwoPage;
import com.swaglabs.automation.pages.InventoryPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckoutTest extends BaseTest {

    private void navigateToCheckoutStepOne() {
        loginAsStandardUser();
        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.addProductToCart("Sauce Labs Backpack");
        inventoryPage.goToCart();
        CartPage cartPage = new CartPage(driver);
        cartPage.proceedToCheckout();
    }

    @Test(groups = {"smoke", "regression"})
    public void testCompleteCheckout() {
        navigateToCheckoutStepOne();
        CheckoutStepOnePage stepOne = new CheckoutStepOnePage(driver);
        stepOne.fillInformation("John", "Doe", "12345");
        stepOne.clickContinueNavigate();

        CheckoutStepTwoPage stepTwo = new CheckoutStepTwoPage(driver);
        Assert.assertTrue(stepTwo.isPageLoaded(), "Overview page should be loaded");
        stepTwo.clickFinish();

        CheckoutCompletePage completePage = new CheckoutCompletePage(driver);
        Assert.assertTrue(completePage.isOrderComplete(), "Order should be complete");
        Assert.assertTrue(completePage.getConfirmationHeader().contains("Thank you"), "Confirmation header is wrong");
    }

    @Test(groups = {"regression"})
    public void testCheckoutEmptyFirstName() {
        navigateToCheckoutStepOne();
        CheckoutStepOnePage stepOne = new CheckoutStepOnePage(driver);
        stepOne.fillInformation("", "Doe", "12345");
        stepOne.clickContinue();
        Assert.assertTrue(stepOne.getErrorMessage().contains("First Name is required"), "Error message is incorrect");
    }

    @Test(groups = {"regression"})
    public void testCheckoutEmptyLastName() {
        navigateToCheckoutStepOne();
        CheckoutStepOnePage stepOne = new CheckoutStepOnePage(driver);
        stepOne.fillInformation("John", "", "12345");
        stepOne.clickContinue();
        Assert.assertTrue(stepOne.getErrorMessage().contains("Last Name is required"), "Error message is incorrect");
    }

    @Test(groups = {"regression"})
    public void testCheckoutEmptyPostalCode() {
        navigateToCheckoutStepOne();
        CheckoutStepOnePage stepOne = new CheckoutStepOnePage(driver);
        stepOne.fillInformation("John", "Doe", "");
        stepOne.clickContinue();
        Assert.assertTrue(stepOne.getErrorMessage().contains("Postal Code is required"), "Error message is incorrect");
    }

    @Test(groups = {"regression"})
    public void testCheckoutAllFieldsEmpty() {
        navigateToCheckoutStepOne();
        CheckoutStepOnePage stepOne = new CheckoutStepOnePage(driver);
        stepOne.fillInformation("", "", "");
        stepOne.clickContinue();
        Assert.assertTrue(stepOne.getErrorMessage().contains("First Name is required"), "Error message is incorrect");
    }

    @Test(groups = {"regression"})
    public void testOrderTotalCalculation() {
        navigateToCheckoutStepOne();
        CheckoutStepOnePage stepOne = new CheckoutStepOnePage(driver);
        stepOne.fillInformation("John", "Doe", "12345");
        stepOne.clickContinueNavigate();

        CheckoutStepTwoPage stepTwo = new CheckoutStepTwoPage(driver);
        double subtotal = stepTwo.getSubtotalValue();
        double tax = stepTwo.getTaxValue();
        double total = stepTwo.getTotalValue();
        
        Assert.assertEquals(subtotal + tax, total, 0.01, "Total calculation is incorrect");
    }

    @Test(groups = {"regression"})
    public void testCancelCheckoutReturnsToCart() {
        navigateToCheckoutStepOne();
        CheckoutStepOnePage stepOne = new CheckoutStepOnePage(driver);
        stepOne.clickCancel();
        Assert.assertTrue(driver.getCurrentUrl().contains("cart"), "Should return to cart");
    }

    @Test(groups = {"regression"})
    public void testCancelOverviewReturnsToInventory() {
        navigateToCheckoutStepOne();
        CheckoutStepOnePage stepOne = new CheckoutStepOnePage(driver);
        stepOne.fillInformation("John", "Doe", "12345");
        stepOne.clickContinueNavigate();

        CheckoutStepTwoPage stepTwo = new CheckoutStepTwoPage(driver);
        stepTwo.clickCancel();
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory"), "Should return to inventory");
    }
}
