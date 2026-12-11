package com.qa.saucedemo.tests;

import com.qa.saucedemo.base.BaseTest;
import com.qa.saucedemo.pages.CartPage;
import com.qa.saucedemo.pages.InventoryPage;
import org.testng.annotations.Test;

import java.util.List;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class CartTests extends BaseTest {

    @Test(groups = {"smoke", "regression"},
          description = "TC_CART_01: Products added from the list appear in the cart")
    public void addedProductsAppearInCart() {
        CartPage cart = openLoginPage().loginAsStandardUser()
                .addToCart("Sauce Labs Backpack")
                .addToCart("Sauce Labs Fleece Jacket")
                .openCart();

        assertEquals(cart.getTitle(), "Your Cart");
        assertEquals(cart.getItemNames(), List.of("Sauce Labs Backpack", "Sauce Labs Fleece Jacket"));
    }

    @Test(groups = "regression", description = "TC_CART_02: Removing an item from the cart")
    public void removeItemFromCart() {
        CartPage cart = openLoginPage().loginAsStandardUser()
                .addToCart("Sauce Labs Backpack")
                .addToCart("Sauce Labs Onesie")
                .openCart()
                .removeItem("Sauce Labs Backpack");

        assertEquals(cart.getItemNames(), List.of("Sauce Labs Onesie"));
    }

    @Test(groups = "regression",
          description = "TC_CART_03: Cart contents are kept after Continue Shopping")
    public void cartPersistsAfterContinueShopping() {
        InventoryPage inventory = openLoginPage().loginAsStandardUser()
                .addToCart("Sauce Labs Bolt T-Shirt")
                .openCart()
                .continueShopping();

        assertTrue(inventory.isLoaded());
        assertEquals(inventory.getCartBadgeCount(), 1);
        assertEquals(inventory.openCart().getItemNames(), List.of("Sauce Labs Bolt T-Shirt"));
    }
}
