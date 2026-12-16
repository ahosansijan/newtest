package com.theinternet.pages;

import aquality.selenium.elements.interfaces.ILink;
import com.theinternet.constants.PagePath;
import org.openqa.selenium.By;

public class SecureAreaPage extends BaseAuthenticationPage {

    private final ILink lnkLogout = getElementFactory().getLink(By.xpath("//a[@href='/logout']"), "Logout");

    public SecureAreaPage() {
        super(By.xpath("//div[@class='example']/h2"), "Secure Area page");
    }

    @Override
    protected PagePath getPath() {
        return PagePath.SECURE_AREA;
    }

    public boolean waitForLogoutLinkDisplayed() {
        return lnkLogout.state().waitForDisplayed();
    }

    public void clickLogout() {
        lnkLogout.click();
    }
}
