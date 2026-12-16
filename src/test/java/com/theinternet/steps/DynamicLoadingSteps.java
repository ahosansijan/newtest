package com.theinternet.steps;

import com.theinternet.pages.DynamicLoadingPage;
import org.testng.Assert;

public class DynamicLoadingSteps extends BaseSteps {

    private final DynamicLoadingPage dynamicLoadingPage = new DynamicLoadingPage();

    public void openDynamicLoadingPage() {
        openPage(dynamicLoadingPage);
    }

    public void clickStart() {
        dynamicLoadingPage.clickStart();
    }

    public void assertLoadingIndicatorAppearsAndDisappears() {
        Assert.assertTrue(dynamicLoadingPage.waitForLoadingIndicatorDisplayed(), "Loading indicator did not appear");
        Assert.assertTrue(dynamicLoadingPage.waitForLoadingIndicatorDisappeared(), "Loading indicator did not disappear");
    }

    public void assertResultText(String expectedText) {
        Assert.assertTrue(dynamicLoadingPage.waitForResultDisplayed(), "Result is not displayed");
        Assert.assertEquals(dynamicLoadingPage.getResultText(), expectedText, "Unexpected result text");
    }
}
