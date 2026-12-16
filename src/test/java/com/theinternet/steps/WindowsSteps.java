package com.theinternet.steps;

import com.theinternet.pages.NewWindowPage;
import com.theinternet.pages.WindowsPage;
import com.theinternet.utils.BrowserTabs;
import org.testng.Assert;

import java.util.Objects;

public class WindowsSteps extends BaseSteps {

    private final WindowsPage windowsPage = new WindowsPage();
    private final NewWindowPage newWindowPage = new NewWindowPage();

    public void openWindowsPage() {
        openPage(windowsPage);
    }

    /**
     * Opens the new window link and switches to the tab it opens.
     *
     * @return handle of the original tab, to return to it later.
     */
    public String openNewTabAndSwitchToIt() {
        String originalTabHandle = BrowserTabs.getCurrentHandle();
        int tabsBefore = BrowserTabs.getCount();
        windowsPage.clickOpenNewWindowLink();
        Assert.assertTrue(BrowserTabs.waitForCountGreaterThan(tabsBefore), "New tab was not opened");
        BrowserTabs.switchToLast();
        return originalTabHandle;
    }

    public void closeCurrentTabAndSwitchTo(String tabHandle) {
        BrowserTabs.closeCurrentAndSwitchTo(Objects.requireNonNull(tabHandle, "Handle of the tab to return to is required"));
    }

    public void assertTabsCount(int expectedCount) {
        Assert.assertEquals(BrowserTabs.getCount(), expectedCount, "Unexpected number of tabs");
    }

    public void assertNewWindowHeading(String expectedHeading) {
        assertPageIsOpened(newWindowPage);
        Assert.assertEquals(newWindowPage.getHeadingText(), expectedHeading, "Unexpected heading in the new tab");
    }

    public void assertTabIsActive(String expectedTabHandle, String expectedHeading) {
        Assert.assertEquals(BrowserTabs.getCurrentHandle(), expectedTabHandle, "Expected tab is not active");
        assertPageIsOpened(windowsPage);
        Assert.assertEquals(windowsPage.getHeadingText(), expectedHeading, "Unexpected heading in the active tab");
    }
}
