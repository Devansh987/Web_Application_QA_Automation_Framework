package com.swaglabs.automation.tests;

import com.swaglabs.automation.base.BaseTest;
import com.swaglabs.automation.pages.CartPage;
import com.swaglabs.automation.pages.InventoryPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;

public class CartTest extends BaseTest {

    private InventoryPage inventoryPage;

    @BeforeMethod(alwaysRun = true)
    public void setupCart() {
        loginAsStandardUser();
        inventoryPage = new InventoryPage(driver);
    }

    @Test(groups = {"smoke", "regression"})
    public void testItemAppearsInCart() {
        inventoryPage.addProductToCart("Sauce Labs Backpack");
        inventoryPage.goToCart();
        CartPage cartPage = new CartPage(driver);
        List<String> items = cartPage.getCartItemNames();
        Assert.assertTrue(items.contains("Sauce Labs Backpack"), "Cart should contain the added item");
    }

    @Test(groups = {"regression"})
    public void testMultipleItemsInCart() {
        inventoryPage.addProductToCart("Sauce Labs Backpack");
        inventoryPage.addProductToCart("Sauce Labs Bike Light");
        inventoryPage.goToCart();
        CartPage cartPage = new CartPage(driver);
        Assert.assertEquals(cartPage.getCartItemCount(), 2, "Cart should contain 2 items");
    }

    @Test(groups = {"regression"})
    public void testRemoveItemFromCart() {
        inventoryPage.addProductToCart("Sauce Labs Backpack");
        inventoryPage.goToCart();
        CartPage cartPage = new CartPage(driver);
        cartPage.removeItem("Sauce Labs Backpack");
        Assert.assertTrue(cartPage.isCartEmpty(), "Cart should be empty");
    }

    @Test(groups = {"regression"})
    public void testContinueShoppingButton() {
        inventoryPage.goToCart();
        CartPage cartPage = new CartPage(driver);
        cartPage.continueShopping();
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory"), "Should navigate back to inventory");
    }

    @Test(groups = {"regression"})
    public void testCartPersistsAcrossNavigation() {
        inventoryPage.addProductToCart("Sauce Labs Backpack");
        inventoryPage.goToCart();
        CartPage cartPage = new CartPage(driver);
        cartPage.continueShopping();
        inventoryPage.goToCart();
        List<String> items = cartPage.getCartItemNames();
        Assert.assertTrue(items.contains("Sauce Labs Backpack"), "Item should persist in cart");
    }

    @Test(groups = {"regression"})
    public void testEmptyCartHasNoItems() {
        inventoryPage.goToCart();
        CartPage cartPage = new CartPage(driver);
        Assert.assertTrue(cartPage.isCartEmpty(), "Cart should be empty without adding any items");
    }
}
