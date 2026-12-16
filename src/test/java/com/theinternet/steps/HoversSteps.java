package com.theinternet.steps;

import com.theinternet.pages.HoversPage;
import org.testng.Assert;

public class HoversSteps extends BaseSteps {

    private final HoversPage hoversPage = new HoversPage();

    public void openHoversPage() {
        openPage(hoversPage);
    }

    public void hoverOverAvatar(int number) {
        hoversPage.hoverOverAvatar(number);
    }

    public void assertCaptionIsNotDisplayed(int number) {
        Assert.assertFalse(hoversPage.isCaptionDisplayed(number),
                "Caption of avatar %d should not be displayed".formatted(number));
    }

    public void assertCaptionIsDisplayed(int number, String expectedName, String expectedLinkText) {
        Assert.assertTrue(hoversPage.waitForCaptionDisplayed(number),
                "Caption of avatar %d is not displayed".formatted(number));
        Assert.assertEquals(hoversPage.getCaptionName(number), expectedName, "Unexpected caption name");
        Assert.assertTrue(hoversPage.isViewProfileLinkDisplayed(number), "'View profile' link is not displayed");
        Assert.assertEquals(hoversPage.getViewProfileLinkText(number), expectedLinkText, "Unexpected link text");
    }
}
