package com.swaglabs.automation.pages.components;

import com.swaglabs.automation.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HeaderComponent extends BasePage {

    private By burgerMenuButton = By.id("react-burger-menu-btn");
    private By cartLink = By.cssSelector("[data-test='shopping-cart-link']");
    private By cartBadge = By.cssSelector("[data-test='shopping-cart-badge']");
    private By logoutLink = By.id("logout_sidebar_link");
    private By closeSidebarButton = By.id("react-burger-cross-btn");

    public HeaderComponent(WebDriver driver) {
        super(driver);
    }

    public void openMenu() {
        click(burgerMenuButton);
        waitUtil.waitForVisibility(logoutLink);
    }

    public void logout() {
        openMenu();
        click(logoutLink);
    }

    public void goToCart() {
        click(cartLink);
    }

    public int getCartItemCount() {
        if (isDisplayed(cartBadge)) {
            String count = getText(cartBadge);
            return Integer.parseInt(count);
        }
        return 0;
    }

    public boolean isCartBadgeDisplayed() {
        return isDisplayed(cartBadge);
    }
}
