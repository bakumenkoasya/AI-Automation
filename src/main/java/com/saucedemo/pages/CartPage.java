package com.saucedemo.pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.$$x;

/**
 * Cart Page Object
 */
public class CartPage {
    private static final Logger log = LoggerFactory.getLogger(CartPage.class);

    private final ElementsCollection cartItems = $$x("//*[@class='cart_item']");
    private final SelenideElement checkoutButton = $x("//*[@id='checkout']");

    @Step("Verify product '{productName}' is in cart")
    public boolean hasProduct(String productName) {
        log.info("Checking if product '{}' exists in cart", productName);
        boolean has = cartItems.filterBy(Condition.text(productName)).first().shouldBe(Condition.visible).isDisplayed();
        log.info("Product '{}' visibility in cart: {}", productName, has);
        return has;
    }

    @Step("Click Checkout button")
    public CheckoutStepOnePage checkout() {
        log.info("Proceeding to checkout");
        checkoutButton.click();
        return new CheckoutStepOnePage();
    }
}
