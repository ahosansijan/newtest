package com.theinternet.pages;

import aquality.selenium.browser.AlertActions;
import aquality.selenium.browser.AqualityServices;
import aquality.selenium.elements.interfaces.IButton;
import aquality.selenium.elements.interfaces.ILabel;
import com.theinternet.constants.PagePath;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class JavaScriptAlertsPage extends BasePage {

    private static final String BUTTON_XPATH_TEMPLATE = "//button[normalize-space()='%s']";

    private final IButton btnJsAlert = getButton("Click for JS Alert");
    private final IButton btnJsConfirm = getButton("Click for JS Confirm");
    private final IButton btnJsPrompt = getButton("Click for JS Prompt");
    private final ILabel lblResult = getElementFactory().getLabel(By.id("result"), "Result");

    public JavaScriptAlertsPage() {
        super(By.xpath("//div[@class='example']/ul"), "JavaScript Alerts page");
    }

    @Override
    protected PagePath getPath() {
        return PagePath.JAVASCRIPT_ALERTS;
    }

    public void clickJsAlert() {
        btnJsAlert.click();
    }

    public void clickJsConfirm() {
        btnJsConfirm.click();
    }

    public void clickJsPrompt() {
        btnJsPrompt.click();
    }

    /**
     * Waits for a JS dialog (alert / confirm / prompt) and returns its text.
     */
    public String getDialogText() {
        return waitForDialog().getText();
    }

    public void acceptDialog() {
        getBrowser().handleAlert(AlertActions.ACCEPT);
    }

    public void dismissDialog() {
        getBrowser().handleAlert(AlertActions.DECLINE);
    }

    public void acceptPromptWithText(String text) {
        waitForDialog();
        getBrowser().handlePromptAlert(AlertActions.ACCEPT, text);
    }

    public String getResultText() {
        return lblResult.getText();
    }

    private Alert waitForDialog() {
        return AqualityServices.getConditionalWait().waitFor(ExpectedConditions.alertIsPresent());
    }

    private IButton getButton(String text) {
        return getElementFactory().getButton(By.xpath(BUTTON_XPATH_TEMPLATE.formatted(text)), text);
    }
}
