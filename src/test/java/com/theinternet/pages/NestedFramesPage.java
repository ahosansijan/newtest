package com.theinternet.pages;

import com.theinternet.constants.PagePath;
import com.theinternet.pages.frames.BottomFrame;
import com.theinternet.pages.frames.TopFrame;
import com.theinternet.utils.FrameHelper;
import org.openqa.selenium.By;

/**
 * Page with nested frames: "frame-top" (left / middle / right) and "frame-bottom".
 */
public class NestedFramesPage extends BasePage {

    private static final By TOP_FRAME_LOCATOR = By.name("frame-top");
    private static final By BOTTOM_FRAME_LOCATOR = By.name("frame-bottom");

    public NestedFramesPage() {
        super(TOP_FRAME_LOCATOR, "Nested Frames page");
    }

    @Override
    protected PagePath getPath() {
        return PagePath.NESTED_FRAMES;
    }

    public TopFrame switchToTopFrame() {
        return FrameHelper.switchToFrame(TOP_FRAME_LOCATOR, TopFrame.class);
    }

    public BottomFrame switchToBottomFrame() {
        return FrameHelper.switchToFrame(BOTTOM_FRAME_LOCATOR, BottomFrame.class);
    }

    public void switchToMainDocument() {
        FrameHelper.switchToDefaultContent();
    }
}