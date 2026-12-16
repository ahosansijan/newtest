package com.theinternet.pages;

import aquality.selenium.browser.AqualityServices;
import aquality.selenium.browser.Browser;
import aquality.selenium.elements.interfaces.IElement;
import aquality.selenium.forms.Form;
import com.theinternet.constants.PagePath;
import com.theinternet.utils.EnvDataReader;
import org.openqa.selenium.By;

public abstract class BasePage extends Form {

    protected BasePage(By uniqueElementLocator, String name) {
        super(uniqueElementLocator, name);
    }

    protected abstract PagePath getPath();

    public void open() {
        getBrowser().goTo(getUrl());
        getBrowser().waitForPageToLoad();
    }

    public boolean waitForOpened() {
        return state().waitForDisplayed() && getUrl().equals(getCurrentUrl());
    }

    public String getCurrentUrl() {
        return getBrowser().getCurrentUrl();
    }

    public String getTitle() {
        return getBrowser().getDriver().getTitle();
    }

    protected void clickAndWaitForPageLoad(IElement element) {
        element.click();
        getBrowser().waitForPageToLoad();
    }

    protected Browser getBrowser() {
        return AqualityServices.getBrowser();
    }

    private String getUrl() {
        return EnvDataReader.getEnvData().getUrl().concat(getPath().getPath());
    }
}
