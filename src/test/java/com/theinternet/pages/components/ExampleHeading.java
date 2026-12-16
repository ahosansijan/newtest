package com.theinternet.pages.components;

import aquality.selenium.forms.Form;
import org.openqa.selenium.By;

/**
 * The h3 heading of the "example" block that most pages of the application have.
 */
public class ExampleHeading extends Form {

    public static final By HEADING_LOCATOR = By.xpath("//div[@class='example']/h3");

    public ExampleHeading() {
        super(HEADING_LOCATOR, "Example heading");
    }

    public String getText() {
        return getFormLabel().getText();
    }
}
