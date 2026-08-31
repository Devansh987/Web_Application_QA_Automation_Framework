package com.swaglabs.automation.pages;

import com.swaglabs.automation.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.stream.Collectors;

public class CartPage extends BasePage {

    private final By pageTitle = By.cssSelector("[data-test='title']");
    private final By cartItems = By.cssSelector("[data-test='inventory-item']");
    private final By cartItemNames = By.cssSelector("[data-test='inventory-item-name']");
    private final By cartItemPrices = By.cssSelector("[data-test='inventory-item-price']");
    private final By continueShoppingButton = By.id("continue-shopping");
    private final By checkoutButton = By.id("checkout");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public boolean isPageLoaded() {
        return "Your Cart".equals(getText(pageTitle));
    }

    public List<String> getCartItemNames() {
        return getElements(cartItemNames).stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }

    public List<String> getCartItemPrices() {
        return getElements(cartItemPrices).stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }

    public int getCartItemCount() {
        return getElements(cartItems).size();
    }

    public void removeItem(String productName) {
        String formattedName = productName.toLowerCase().replace(" ", "-").replace("(", "").replace(")", "");
        By removeBtn = By.cssSelector("[data-test='remove-" + formattedName + "']");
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
                if (tempWait.waitForInvisibility(removeBtn)) {
                    return;
                }
            } catch (Exception e) {
                // Ignore and retry
            }
        }
        click(removeBtn);
    }

    public void continueShopping() {
        clickNavigate(continueShoppingButton, "inventory");
    }

    public void proceedToCheckout() {
        clickNavigate(checkoutButton, "checkout");
    }

    public boolean isCartEmpty() {
        return getElements(cartItems).isEmpty();
    }
}
