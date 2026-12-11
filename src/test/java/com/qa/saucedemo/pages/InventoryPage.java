package com.qa.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class InventoryPage extends BasePage {

    private final By pageTitle = dataTest("title");
    private final By inventoryItems = dataTest("inventory-item");
    private final By itemNames = dataTest("inventory-item-name");
    private final By itemPrices = dataTest("inventory-item-price");
    private final By sortDropdown = dataTest("product-sort-container");
    private final By cartBadge = dataTest("shopping-cart-badge");
    private final By cartLink = dataTest("shopping-cart-link");
    private final By menuButton = By.id("react-burger-menu-btn");
    private final By logoutLink = dataTest("logout-sidebar-link");
    private final By resetAppLink = dataTest("reset-sidebar-link");

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    public String getTitle() {
        return getText(pageTitle);
    }

    public boolean isLoaded() {
        return isDisplayed(pageTitle) && getTitle().equals("Products");
    }

    public int getProductCount() {
        waitForVisible(inventoryItems);
        return findAll(inventoryItems).size();
    }

    public List<String> getProductNames() {
        waitForVisible(itemNames);
        return findAll(itemNames).stream().map(WebElement::getText).toList();
    }

    public List<Double> getProductPrices() {
        waitForVisible(itemPrices);
        return findAll(itemPrices).stream()
                .map(e -> Double.parseDouble(e.getText().replace("$", "").trim()))
                .toList();
    }

    /** Sort values: az, za, lohi, hilo */
    public InventoryPage sortBy(String value) {
        selectByValue(sortDropdown, value);
        return this;
    }

    /** Product name -> data-test id, e.g. "Sauce Labs Backpack" -> add-to-cart-sauce-labs-backpack */
    private static String slug(String productName) {
        return productName.toLowerCase().replaceAll("[^a-z0-9]+", "-").replaceAll("(^-|-$)", "");
    }

    public InventoryPage addToCart(String productName) {
        click(dataTest("add-to-cart-" + slug(productName)));
        return this;
    }

    public InventoryPage removeFromCart(String productName) {
        click(dataTest("remove-" + slug(productName)));
        return this;
    }

    public boolean isRemoveButtonShown(String productName) {
        return isDisplayed(dataTest("remove-" + slug(productName)));
    }

    /** Returns 0 when the badge is not shown (empty cart). */
    public int getCartBadgeCount() {
        return isDisplayed(cartBadge) ? Integer.parseInt(getText(cartBadge)) : 0;
    }

    public CartPage openCart() {
        click(cartLink);
        return new CartPage(driver);
    }

    public ProductDetailsPage openProduct(String productName) {
        click(By.xpath("//div[@data-test='inventory-item-name' and normalize-space()='" + productName + "']"));
        return new ProductDetailsPage(driver);
    }

    public InventoryPage resetAppState() {
        click(menuButton);
        click(resetAppLink);
        driver.navigate().refresh();
        return this;
    }

    public LoginPage logout() {
        click(menuButton);
        click(logoutLink);
        return new LoginPage(driver);
    }
}
