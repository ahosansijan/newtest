package com.theinternet.pages;

import aquality.selenium.elements.ElementType;
import aquality.selenium.elements.interfaces.ILink;
import com.theinternet.constants.MainPageNavigation;
import com.theinternet.constants.PagePath;
import org.openqa.selenium.By;

public class MainPage extends BasePage {

    private static final By HEADING_LOCATOR = By.xpath("//h1[@class='heading']");
    private static final By EXAMPLE_LINKS_LOCATOR = By.xpath("//div[@id='content']/ul/li/a");

    public MainPage() {
        super(HEADING_LOCATOR, "Main page");
    }

    @Override
    protected PagePath getPath() {
        return PagePath.MAIN;
    }

    public String getHeadingText() {
        return getFormLabel().getText();
    }

    public int getExampleLinksCount() {
        return getElementFactory().findElements(EXAMPLE_LINKS_LOCATOR, "Example link", ElementType.LINK).size();
    }

    public void clickNavigationLink(MainPageNavigation navigation) {
        clickAndWaitForPageLoad(getNavigationLink(navigation));
    }

    private ILink getNavigationLink(MainPageNavigation navigation) {
        return getElementFactory().getLink(By.linkText(navigation.getLabel()), navigation.getLabel());
    }
}
