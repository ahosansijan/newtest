package com.theinternet.utils;

import aquality.selenium.browser.AqualityServices;
import aquality.selenium.browser.IBrowserTabNavigation;
import lombok.experimental.UtilityClass;

/**
 * Browser tab operations, so steps do not work with the browser API directly.
 */
@UtilityClass
public class BrowserTabs {

    public String getCurrentHandle() {
        return tabs().getCurrentHandle();
    }

    public int getCount() {
        return tabs().getHandles().size();
    }

    /**
     * Waits (with the framework's condition timeout) until more than {@code count} tabs are open.
     */
    public boolean waitForCountGreaterThan(int count) {
        return AqualityServices.getConditionalWait().waitFor(() -> getCount() > count);
    }

    public void switchToLast() {
        tabs().switchToLast();
    }

    public void closeCurrentAndSwitchTo(String handle) {
        tabs().close();
        tabs().switchTo(handle);
    }

    private IBrowserTabNavigation tabs() {
        return AqualityServices.getBrowser().tabs();
    }
}
