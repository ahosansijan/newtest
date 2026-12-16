package com.theinternet.utils;

import aquality.selenium.browser.AqualityServices;
import aquality.selenium.browser.IBrowserTabNavigation;
import lombok.experimental.UtilityClass;

@UtilityClass
public class BrowserTabs {

    public String getCurrentHandle() {
        return tabs().getCurrentHandle();
    }

    public int getCount() {
        return tabs().getHandles().size();
    }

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
