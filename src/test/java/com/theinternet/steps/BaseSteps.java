package com.theinternet.steps;

import com.theinternet.pages.BasePage;
import org.testng.Assert;

/**
 * Common steps for all steps classes.
 */
public abstract class BaseSteps {

    protected void openPage(BasePage page) {
        page.open();
        assertPageIsOpened(page);
    }

    protected void assertPageIsOpened(BasePage page) {
        Assert.assertTrue(page.waitForOpened(),
                "%s is not opened. Current URL: %s".formatted(page.getName(), page.getCurrentUrl()));
    }
}
