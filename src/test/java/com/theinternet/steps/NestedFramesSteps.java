package com.theinternet.steps;

import com.theinternet.pages.NestedFramesPage;
import com.theinternet.pages.frames.BottomFrame;
import com.theinternet.pages.frames.MiddleFrame;
import org.testng.Assert;

/**
 * Each check switches into its frame and always returns to the main document, even if it fails.
 */
public class NestedFramesSteps extends BaseSteps {

    private final NestedFramesPage nestedFramesPage = new NestedFramesPage();

    public void openNestedFramesPage() {
        openPage(nestedFramesPage);
    }

    public void assertMiddleFrameText(String expectedText) {
        try {
            MiddleFrame middleFrame = nestedFramesPage.switchToTopFrame().switchToMiddleFrame();
            Assert.assertEquals(middleFrame.getText(), expectedText, "Unexpected middle frame text");
        } finally {
            nestedFramesPage.switchToMainDocument();
        }
    }

    public void assertBottomFrameText(String expectedText) {
        try {
            BottomFrame bottomFrame = nestedFramesPage.switchToBottomFrame();
            Assert.assertEquals(bottomFrame.getText(), expectedText, "Unexpected bottom frame text");
        } finally {
            nestedFramesPage.switchToMainDocument();
        }
    }
}