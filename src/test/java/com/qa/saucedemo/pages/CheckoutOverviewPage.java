package com.qa.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

/** Checkout step two: order summary with item total, tax and total. */
public class CheckoutOverviewPage extends BasePage {

    private final By itemPrices = dataTest("inventory-item-price");
    private final By itemNames = dataTest("inventory-item-name");
    private final By subtotalLabel = dataTest("subtotal-label");
    private final By taxLabel = dataTest("tax-label");
    private final By totalLabel = dataTest("total-label");
    private final By finishButton = dataTest("finish");

    public CheckoutOverviewPage(WebDriver driver) {
        super(driver);
    }

    public List<String> getItemNames() {
        waitForVisible(finishButton);
        return findAll(itemNames).stream().map(WebElement::getText).toList();
    }

    public double sumOfItemPrices() {
        waitForVisible(finishButton);
        return findAll(itemPrices).stream()
                .mapToDouble(e -> Double.parseDouble(e.getText().replace("$", "")))
                .sum();
    }

    /** "Item total: $39.98" -> 39.98 */
    private double amountFrom(By label) {
        String text = getText(label);
        return Double.parseDouble(text.substring(text.indexOf('$') + 1));
    }

    public double getSubtotal() {
        return amountFrom(subtotalLabel);
    }

    public double getTax() {
        return amountFrom(taxLabel);
    }

    public double getTotal() {
        return amountFrom(totalLabel);
    }

    public CheckoutCompletePage finish() {
        click(finishButton);
        return new CheckoutCompletePage(driver);
    }
}
