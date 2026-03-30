package com.saucedemo.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static com.codeborne.selenide.Selenide.$x;

/**
 * Checkout Step One Page Object - Customer Information
 */
public class CheckoutStepOnePage {
    private static final Logger log = LoggerFactory.getLogger(CheckoutStepOnePage.class);

    private final SelenideElement firstNameInput = $x("//*[@id='first-name']");
    private final SelenideElement lastNameInput = $x("//*[@id='last-name']");
    private final SelenideElement postalCodeInput = $x("//*[@id='postal-code']");
    private final SelenideElement continueButton = $x("//*[@id='continue']");

    @Step("Fill customer info: {firstName} {lastName}, {postalCode}")
    public CheckoutStepTwoPage fillInformation(String firstName, String lastName, String postalCode) {
        log.info("Filling information: {} {}, {}", firstName, lastName, postalCode);
        firstNameInput.setValue(firstName);
        lastNameInput.setValue(lastName);
        postalCodeInput.setValue(postalCode);
        continueButton.click();
        return new CheckoutStepTwoPage();
    }
}
