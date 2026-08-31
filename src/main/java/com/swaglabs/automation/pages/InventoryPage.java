package com.swaglabs.automation.pages;

import com.swaglabs.automation.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.stream.Collectors;

public class InventoryPage extends BasePage {

    private final By pageTitle = By.cssSelector("[data-test='title']");
    private final By inventoryItems = By.cssSelector("[data-test='inventory-item']");
    private final By inventoryItemNames = By.cssSelector("[data-test='inventory-item-name']");
    private final By inventoryItemPrices = By.cssSelector("[data-test='inventory-item-price']");
    private final By sortDropdown = By.cssSelector("[data-test='product-sort-container']");
    private final By cartBadge = By.cssSelector("[data-test='shopping-cart-badge']");
    private final By cartLink = By.cssSelector("[data-test='shopping-cart-link']");

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    public boolean isPageLoaded() {
        return "Products".equals(getPageTitle());
    }

    public String getPageTitle() {
        return getText(pageTitle);
    }

    public int getProductCount() {
        return getElements(inventoryItems).size();
    }

    public List<String> getProductNames() {
        return getElements(inventoryItemNames).stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }

    public List<String> getProductPrices() {
        return getElements(inventoryItemPrices).stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }

    public void addProductToCart(String productName) {
        String formattedName = productName.toLowerCase().replace(" ", "-").replace("(", "").replace(")", "");
        By addToCartBtn = By.cssSelector("[data-test='add-to-cart-" + formattedName + "']");
        By removeBtn = By.cssSelector("[data-test='remove-" + formattedName + "']");
        for (int i = 0; i < 3; i++) {
            try {
                WebElement element = driver.findElement(addToCartBtn);
                if (i == 0) {
                    element.click();
                } else {
                    ((org.openqa.selenium.JavascriptExecutor) driver)
                        .executeScript("arguments[0].click();", element);
                }
                com.swaglabs.automation.utils.WaitUtil tempWait = new com.swaglabs.automation.utils.WaitUtil(driver, 1);
                if (tempWait.waitForVisibility(removeBtn) != null) {
                    return;
                }
            } catch (Exception e) {
                // Ignore and retry
            }
        }
        click(addToCartBtn);
    }

    public void removeProduct(String productName) {
        String formattedName = productName.toLowerCase().replace(" ", "-").replace("(", "").replace(")", "");
        By removeBtn = By.cssSelector("[data-test='remove-" + formattedName + "']");
        By addToCartBtn = By.cssSelector("[data-test='add-to-cart-" + formattedName + "']");
        for (int i = 0; i < 3; i++) {
            try {
                WebElement element = driver.findElement(removeBtn);
                if (i == 0) {
                    element.click();
                } else {
                    ((org.openqa.selenium.JavascriptExecutor) driver)
                        .executeScript("arguments[0].click();", element);
                }
                com.swaglabs.automation.utils.WaitUtil tempWait = new com.swaglabs.automation.utils.WaitUtil(driver, 1);
                if (tempWait.waitForVisibility(addToCartBtn) != null) {
                    return;
                }
            } catch (Exception e) {
                // Ignore and retry
            }
        }
        click(removeBtn);
    }

    public void sortBy(String value) {
        selectByValue(sortDropdown, value);
    }

    public int getCartBadgeCount() {
        if (!isDisplayed(cartBadge)) {
            return 0;
        }
        String text = getText(cartBadge);
        return text.isEmpty() ? 0 : Integer.parseInt(text);
    }

    public void goToCart() {
        clickNavigate(cartLink, "cart");
    }

    public void clickProductName(String productName) {
        By productLink = By.xpath(String.format("//div[@data-test='inventory-item-name' and text()='%s']", productName));
        click(productLink);
    }
}
