package com.theinternet.utils;

import aquality.selenium.browser.AqualityServices;
import lombok.experimental.UtilityClass;
import org.openqa.selenium.By;

@UtilityClass
public class FrameHelper {
    private final String CANNOT_CREATE_FRAME_MSG = "Cannot create frame object %s";

    public <T> T switchToFrame(By locator, Class<T> pageClass) {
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
            throw new RuntimeException(CANNOT_CREATE_FRAME_MSG.formatted(pageClass.getSimpleName()), e);
        }
    }

    public void switchToDefaultContent() {
        AqualityServices.getBrowser().getDriver().switchTo().defaultContent();
    }
}
