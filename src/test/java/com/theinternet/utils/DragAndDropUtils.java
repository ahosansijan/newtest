package com.theinternet.utils;

import aquality.selenium.browser.AqualityServices;
import lombok.experimental.UtilityClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

import static aquality.selenium.browser.AqualityServices.getBrowser;

/**
 * Drag and drop with the raw Selenium Actions API (real mouse events, no JavaScript).
 */
@UtilityClass
public class DragAndDropUtils {
    private final Duration STEP_PAUSE = Duration.ofMillis(200);
    private final int START_DRAG_OFFSET = 10;

    /**
     * Presses the mouse on the source, moves it a little to start the drag, moves it over the
     * target and releases it there. The whole gesture is sent in one perform(): the browser starts
     * an HTML5 drag only after the pointer moves with the button held, and splitting the gesture
     * into separate performs cancels the drag.
     */
    public void dragAndDrop(WebElement source, WebElement target) {
        new Actions(getBrowser().getDriver())
                .clickAndHold(source)
                .pause(STEP_PAUSE)
                .moveByOffset(START_DRAG_OFFSET, START_DRAG_OFFSET)
                .pause(STEP_PAUSE)
                .moveToElement(target)
                .pause(STEP_PAUSE)
                .release(target)
                .perform();
    }
}
