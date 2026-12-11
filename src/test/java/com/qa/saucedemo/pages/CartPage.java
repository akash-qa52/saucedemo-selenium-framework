package com.qa.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class CartPage extends BasePage {

    private final By pageTitle = dataTest("title");
    private final By cartItemNames = dataTest("inventory-item-name");
    private final By checkoutButton = dataTest("checkout");
    private final By continueShoppingButton = dataTest("continue-shopping");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public String getTitle() {
        return getText(pageTitle);
    }

    public List<String> getItemNames() {
        waitForVisible(pageTitle);
        return findAll(cartItemNames).stream().map(WebElement::getText).toList();
    }

    public CartPage removeItem(String productName) {
        String slug = productName.toLowerCase().replaceAll("[^a-z0-9]+", "-").replaceAll("(^-|-$)", "");
        click(dataTest("remove-" + slug));
        return this;
    }

    public InventoryPage continueShopping() {
        click(continueShoppingButton);
        return new InventoryPage(driver);
    }

    public CheckoutInfoPage checkout() {
        click(checkoutButton);
        return new CheckoutInfoPage(driver);
    }
}
