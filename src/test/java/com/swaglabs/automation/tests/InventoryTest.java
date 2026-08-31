package com.swaglabs.automation.tests;

import com.swaglabs.automation.base.BaseTest;
import com.swaglabs.automation.pages.InventoryPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class InventoryTest extends BaseTest {

    private InventoryPage inventoryPage;

    @BeforeMethod(alwaysRun = true)
    public void setupInventory() {
        loginAsStandardUser();
        inventoryPage = new InventoryPage(driver);
    }

    @Test(groups = {"smoke", "regression"})
    public void testAllProductsDisplayed() {
        Assert.assertEquals(inventoryPage.getProductCount(), 6, "Product count should be 6");
    }

    @Test(groups = {"regression"})
    public void testProductNamesVisible() {
        List<String> names = inventoryPage.getProductNames();
        Assert.assertFalse(names.isEmpty(), "Product names should not be empty");
        for (String name : names) {
            Assert.assertFalse(name.trim().isEmpty(), "Product name should not be blank");
        }
    }

    @Test(groups = {"regression"})
    public void testProductPricesVisible() {
        List<String> prices = inventoryPage.getProductPrices();
        Assert.assertFalse(prices.isEmpty(), "Product prices should not be empty");
        for (String price : prices) {
            Assert.assertTrue(price.startsWith("$"), "Product price should start with $");
        }
    }

    @Test(groups = {"regression"})
    public void testSortByNameAZ() {
        inventoryPage.sortBy("az");
        List<String> names = inventoryPage.getProductNames();
        List<String> sortedNames = new ArrayList<>(names);
        Collections.sort(sortedNames);
        Assert.assertEquals(names, sortedNames, "Names should be sorted A to Z");
    }

    @Test(groups = {"regression"})
    public void testSortByNameZA() {
        inventoryPage.sortBy("za");
        List<String> names = inventoryPage.getProductNames();
        List<String> sortedNames = new ArrayList<>(names);
        sortedNames.sort(Collections.reverseOrder());
        Assert.assertEquals(names, sortedNames, "Names should be sorted Z to A");
    }

    @Test(groups = {"regression"})
    public void testSortByPriceLowToHigh() {
        inventoryPage.sortBy("lohi");
        List<String> prices = inventoryPage.getProductPrices();
        List<Double> doublePrices = parsePrices(prices);
        List<Double> sortedPrices = new ArrayList<>(doublePrices);
        Collections.sort(sortedPrices);
        Assert.assertEquals(doublePrices, sortedPrices, "Prices should be sorted low to high");
    }

    @Test(groups = {"regression"})
    public void testSortByPriceHighToLow() {
        inventoryPage.sortBy("hilo");
        List<String> prices = inventoryPage.getProductPrices();
        List<Double> doublePrices = parsePrices(prices);
        List<Double> sortedPrices = new ArrayList<>(doublePrices);
        sortedPrices.sort(Collections.reverseOrder());
        Assert.assertEquals(doublePrices, sortedPrices, "Prices should be sorted high to low");
    }

    @Test(groups = {"smoke", "regression"})
    public void testAddSingleItemToCart() {
        inventoryPage.addProductToCart("Sauce Labs Backpack");
        Assert.assertEquals(inventoryPage.getCartBadgeCount(), 1, "Cart badge count should be 1");
    }

    @Test(groups = {"regression"})
    public void testAddMultipleItemsToCart() {
        inventoryPage.addProductToCart("Sauce Labs Backpack");
        inventoryPage.addProductToCart("Sauce Labs Bike Light");
        Assert.assertEquals(inventoryPage.getCartBadgeCount(), 2, "Cart badge count should be 2");
    }

    @Test(groups = {"regression"})
    public void testRemoveItemFromInventory() {
        inventoryPage.addProductToCart("Sauce Labs Backpack");
        inventoryPage.removeProduct("Sauce Labs Backpack");
        int count = 0;
        try {
            count = inventoryPage.getCartBadgeCount();
        } catch (Exception e) {
            // Element might not be displayed when count is 0
        }
        Assert.assertEquals(count, 0, "Cart badge should be 0 or not displayed");
    }

    private List<Double> parsePrices(List<String> prices) {
        List<Double> result = new ArrayList<>();
        for (String price : prices) {
            result.add(Double.parseDouble(price.replace("$", "")));
        }
        return result;
    }
}
