package com.theinternet.pages;

import aquality.selenium.elements.interfaces.ILink;
import com.theinternet.constants.PagePath;
import com.theinternet.pages.components.ExampleHeading;
import org.openqa.selenium.By;

public class WindowsPage extends BasePage {

    private static final By OPEN_NEW_WINDOW_LINK_LOCATOR =
            By.xpath("//a[@href='/%s']".formatted(PagePath.NEW_WINDOW.getPath()));

    private final ILink lnkOpenNewWindow = getElementFactory().getLink(OPEN_NEW_WINDOW_LINK_LOCATOR, "Click Here");
    private final ExampleHeading heading = new ExampleHeading();

    public WindowsPage() {
        super(OPEN_NEW_WINDOW_LINK_LOCATOR, "Windows page");
    }

    @Override
    protected PagePath getPath() {
        return PagePath.WINDOWS;
    }

    public void clickOpenNewWindowLink() {
        lnkOpenNewWindow.click();
    }

    public String getHeadingText() {
        return heading.getText();
    }
}
