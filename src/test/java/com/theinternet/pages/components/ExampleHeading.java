package com.theinternet.pages.components;

import aquality.selenium.forms.Form;
import org.openqa.selenium.By;

public class ExampleHeading extends Form {

    public static final By HEADING_LOCATOR = By.xpath("//div[@class='example']/h3");

    public ExampleHeading() {
        super(HEADING_LOCATOR, "Example heading");
    }

    public String getText() {
        return getFormLabel().getText();
    }
}
