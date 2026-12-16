package com.theinternet.pages.frames;

import aquality.selenium.forms.Form;
import com.theinternet.utils.FrameHelper;
import org.openqa.selenium.By;

/**
 * "frame-top" of the Nested Frames page: a frameset with the left, middle and right frames.
 */
public class TopFrame extends Form {

    private static final By MIDDLE_FRAME_LOCATOR = By.name("frame-middle");

    public TopFrame() {
        super(MIDDLE_FRAME_LOCATOR, "Top frame");
    }

    public MiddleFrame switchToMiddleFrame() {
        return FrameHelper.switchToFrame(MIDDLE_FRAME_LOCATOR, MiddleFrame.class);
    }
}
