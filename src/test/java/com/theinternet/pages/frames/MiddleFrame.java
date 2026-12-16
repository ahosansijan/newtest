package com.theinternet.pages.frames;

import aquality.selenium.forms.Form;
import org.openqa.selenium.By;

public class MiddleFrame extends Form {

    public MiddleFrame() {
        super(By.id("content"), "Middle frame");
    }

    public String getText() {
        return getFormLabel().getText().trim();
    }
}
