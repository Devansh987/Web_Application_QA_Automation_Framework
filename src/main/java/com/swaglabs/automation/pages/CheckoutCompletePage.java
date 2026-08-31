package com.swaglabs.automation.pages;

import com.swaglabs.automation.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutCompletePage extends BasePage {

    private final By completeHeader = By.cssSelector("[data-test='complete-header']");
    private final By completeText = By.cssSelector("[data-test='complete-text']");
    private final By backHomeButton = By.id("back-to-products");

    public CheckoutCompletePage(WebDriver driver) {
        super(driver);
    }

    public String getConfirmationHeader() {
        return getText(completeHeader);
    }

    public String getConfirmationText() {
        return getText(completeText);
    }

    public void clickBackHome() {
        clickNavigate(backHomeButton, "inventory");
    }

    public boolean isOrderComplete() {
        return getConfirmationHeader().toLowerCase().contains("thank you");
    }
}
