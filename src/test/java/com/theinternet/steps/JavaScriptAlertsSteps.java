package com.theinternet.steps;

import com.theinternet.pages.JavaScriptAlertsPage;
import org.testng.Assert;

public class JavaScriptAlertsSteps extends BaseSteps {

    private final JavaScriptAlertsPage javaScriptAlertsPage = new JavaScriptAlertsPage();

    public void openJavaScriptAlertsPage() {
        openPage(javaScriptAlertsPage);
    }

    public void acceptJsAlertWithText(String expectedAlertText) {
        javaScriptAlertsPage.clickJsAlert();
        Assert.assertEquals(javaScriptAlertsPage.getDialogText(), expectedAlertText, "Unexpected JS Alert text");
        javaScriptAlertsPage.acceptDialog();
    }

    public void dismissJsConfirmWithText(String expectedConfirmText) {
        javaScriptAlertsPage.clickJsConfirm();
        Assert.assertEquals(javaScriptAlertsPage.getDialogText(), expectedConfirmText, "Unexpected JS Confirm text");
        javaScriptAlertsPage.dismissDialog();
    }

    public void acceptJsPromptWithText(String textToEnter) {
        javaScriptAlertsPage.clickJsPrompt();
        javaScriptAlertsPage.acceptPromptWithText(textToEnter);
    }

    public void assertResult(String expectedResult) {
        Assert.assertEquals(javaScriptAlertsPage.getResultText(), expectedResult, "Unexpected Result text");
    }

    public void assertPromptResult(String enteredText, String resultTemplate) {
        assertResult(resultTemplate.formatted(enteredText));
    }
}
