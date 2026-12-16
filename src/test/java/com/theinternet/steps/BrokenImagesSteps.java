package com.theinternet.steps;

import com.theinternet.pages.BrokenImagesPage;
import com.theinternet.utils.ScreenshotUtils;
import org.testng.Assert;

import java.nio.file.Path;

public class BrokenImagesSteps extends BaseSteps {

    private final BrokenImagesPage brokenImagesPage = new BrokenImagesPage();

    public void openBrokenImagesPage() {
        openPage(brokenImagesPage);
    }

    public void assertImagesCount(int expectedCount) {
        Assert.assertEquals(brokenImagesPage.getImagesCount(), expectedCount, "Unexpected number of images");
    }

    public void assertBrokenImagesCount(int expectedCount) {
        Assert.assertEquals(brokenImagesPage.getBrokenImagesCount(), expectedCount, "Unexpected number of broken images");
    }

    public Path takeScreenshot(String name) {
        return ScreenshotUtils.takeScreenshot(name);
    }

    public void assertScreenshotIsSaved(Path screenshot) {
        Assert.assertTrue(screenshot.toFile().length() > 0, "Screenshot was not saved: " + screenshot);
    }
}
