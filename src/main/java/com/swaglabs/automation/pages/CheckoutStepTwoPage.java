package com.swaglabs.automation.pages;

import com.swaglabs.automation.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.stream.Collectors;

public class CheckoutStepTwoPage extends BasePage {

    private final By pageTitle = By.cssSelector("[data-test='title']");
    private final By itemNames = By.cssSelector("[data-test='inventory-item-name']");
    private final By subtotalLabel = By.cssSelector("[data-test='subtotal-label']");
    private final By taxLabel = By.cssSelector("[data-test='tax-label']");
    private final By totalLabel = By.cssSelector("[data-test='total-label']");
    private final By finishButton = By.id("finish");
    private final By cancelButton = By.id("cancel");

    public CheckoutStepTwoPage(WebDriver driver) {
        super(driver);
    }

    public boolean isPageLoaded() {
        return "Checkout: Overview".equals(getText(pageTitle));
    }

    public List<String> getItemNames() {
        return getElements(itemNames).stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }

    public String getSubtotal() {
        return getText(subtotalLabel);
    }

    public String getTax() {
        return getText(taxLabel);
    }

    public String getTotal() {
        return getText(totalLabel);
    }

    public double getSubtotalValue() {
        return Double.parseDouble(getSubtotal().replaceAll("[^0-9.]", ""));
    }

    public double getTaxValue() {
        return Double.parseDouble(getTax().replaceAll("[^0-9.]", ""));
    }

    public double getTotalValue() {
        return Double.parseDouble(getTotal().replaceAll("[^0-9.]", ""));
    }

    public void clickFinish() {
        clickNavigate(finishButton, "complete");
    }

    public void clickCancel() {
        clickNavigate(cancelButton, "inventory");
    }
}
