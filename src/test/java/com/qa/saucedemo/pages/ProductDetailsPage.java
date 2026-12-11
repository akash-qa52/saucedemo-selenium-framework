package com.qa.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductDetailsPage extends BasePage {

    private final By name = dataTest("inventory-item-name");
    private final By price = dataTest("inventory-item-price");
    private final By description = dataTest("inventory-item-desc");
    private final By addToCartButton = dataTest("add-to-cart");
    private final By backButton = dataTest("back-to-products");

    public ProductDetailsPage(WebDriver driver) {
        super(driver);
    }

    public String getName() {
        return getText(name);
    }

    public double getPrice() {
        return Double.parseDouble(getText(price).replace("$", ""));
    }

    public String getDescription() {
        return getText(description);
    }

    public ProductDetailsPage addToCart() {
        click(addToCartButton);
        return this;
    }

    public InventoryPage backToProducts() {
        click(backButton);
        return new InventoryPage(driver);
    }
}
