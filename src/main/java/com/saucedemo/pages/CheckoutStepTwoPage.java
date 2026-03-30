package com.saucedemo.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static com.codeborne.selenide.Selenide.$x;

/**
 * Checkout Step Two Page Object - Order Overview
 */
public class CheckoutStepTwoPage {
    private static final Logger log = LoggerFactory.getLogger(CheckoutStepTwoPage.class);

    private final SelenideElement finishButton = $x("//*[@id='finish']");

    @Step("Finish order")
    public CheckoutCompletePage finish() {
        log.info("Finishing order");
        finishButton.click();
        return new CheckoutCompletePage();
    }
}
