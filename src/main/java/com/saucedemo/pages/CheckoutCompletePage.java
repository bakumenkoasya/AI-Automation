package com.saucedemo.pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static com.saucedemo.data.Constants.THANK_YOU_MESSAGE;
import static com.codeborne.selenide.Selenide.$x;

/**
 * Checkout Complete Page Object
 */
public class CheckoutCompletePage {
    private static final Logger log = LoggerFactory.getLogger(CheckoutCompletePage.class);

    private final SelenideElement completeHeader = $x("//*[@class='complete-header']");

    @Step("Verify order is complete")
    public boolean isOrderComplete() {
        boolean complete = completeHeader.shouldHave(Condition.text(THANK_YOU_MESSAGE)).isDisplayed();
        log.info("Order completion status: {}", complete);
        return complete;
    }
}
