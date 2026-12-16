package com.theinternet.pages;

import com.theinternet.constants.PagePath;
import com.theinternet.pages.components.ExampleHeading;

public class NewWindowPage extends BasePage {

    private final ExampleHeading heading = new ExampleHeading();

    public NewWindowPage() {
        super(ExampleHeading.HEADING_LOCATOR, "New Window page");
    }

    @Override
    protected PagePath getPath() {
        return PagePath.NEW_WINDOW;
    }

    public String getHeadingText() {
        return heading.getText();
    }
}
