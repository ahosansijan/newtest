package com.theinternet.pages.frames;

import aquality.selenium.forms.Form;
import org.openqa.selenium.By;

/**
 * "frame-middle", nested in the top frame of the Nested Frames page.
 */
public class MiddleFrame extends Form {

    public MiddleFrame() {
        super(By.id("content"), "Middle frame");
    }

    public String getText() {
        return getFormLabel().getText().trim();
    }
}
