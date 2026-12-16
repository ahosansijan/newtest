package com.theinternet.pages.frames;

import aquality.selenium.forms.Form;
import org.openqa.selenium.By;

/**
 * "frame-bottom" of the Nested Frames page.
 */
public class BottomFrame extends Form {

    public BottomFrame() {
        super(By.tagName("body"), "Bottom frame");
    }

    public String getText() {
        return getFormLabel().getText().trim();
    }
}
