package com.theinternet.pages;

import aquality.selenium.elements.interfaces.ILabel;
import org.openqa.selenium.By;

/**
 * Base for the Form Authentication pages (login and secure area), which both show a flash message.
 * Errors are rendered red (class "error"), successes green (class "success").
 */
public abstract class BaseAuthenticationPage extends BasePage {

    private static final By FLASH_MESSAGE_LOCATOR = By.id("flash");

    private final ILabel lblFlashMessage = getElementFactory().getLabel(FLASH_MESSAGE_LOCATOR, "Flash message");

    protected BaseAuthenticationPage(By uniqueElementLocator, String name) {
        super(uniqueElementLocator, name);
    }

    public boolean waitForFlashMessageDisplayed() {
        return lblFlashMessage.state().waitForDisplayed();
    }

    public String getFlashMessageText() {
        return lblFlashMessage.getText();
    }
}
