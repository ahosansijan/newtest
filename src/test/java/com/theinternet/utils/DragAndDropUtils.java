package com.theinternet.utils;

import lombok.experimental.UtilityClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

import static aquality.selenium.browser.AqualityServices.getBrowser;

@UtilityClass
public class DragAndDropUtils {
    private final Duration STEP_PAUSE = Duration.ofMillis(200);
    private final int START_DRAG_OFFSET = 10;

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
