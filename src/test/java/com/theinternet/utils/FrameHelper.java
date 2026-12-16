package com.theinternet.utils;

import aquality.selenium.browser.AqualityServices;
import lombok.experimental.UtilityClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.lang.reflect.InvocationTargetException;

/**
 * Switches between frames. Aquality Selenium has no frame API, so this uses the WebDriver.
 */
@UtilityClass
public class FrameHelper {
    private final String CANNOT_CREATE_FRAME_MSG = "Cannot create frame object %s";

    /**
     * Waits until the frame is available, switches into it and returns the object that describes its content.
     *
     * @param pageClass locator of the frame/iframe element in the current document.
     * @param locator   class of the frame object; must have a public no-argument constructor.
     */
    public static <T> T switchToFrame(By locator, Class<T> pageClass) {
        AqualityServices.getBrowser()
                .getDriver()
                .switchTo()
                .frame(
                        AqualityServices.getBrowser()
                                .getDriver()
                                .findElement(locator)
                );

        try {
            return pageClass.getDeclaredConstructor().newInstance();
        } catch (Exception e) {
            throw new RuntimeException(String.format("Cannot create page %s", pageClass.getSimpleName()), e);
        }
    }

    public void switchToDefaultContent() {
        AqualityServices.getBrowser().getDriver().switchTo().defaultContent();
    }
}
