package com.theinternet.steps;

import com.theinternet.pages.BaseAuthenticationPage;
import com.theinternet.pages.LoginPage;
import com.theinternet.pages.SecureAreaPage;
import org.testng.Assert;

public class LoginSteps extends BaseSteps {

    private final LoginPage loginPage = new LoginPage();
    private final SecureAreaPage secureAreaPage = new SecureAreaPage();

    public void login(String username, String password) {
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        loginPage.clickLogin();
    }

    public void logout() {
        secureAreaPage.clickLogout();
    }

    public void assertLoginPageIsOpened() {
        assertPageIsOpened(loginPage);
    }

    public void assertSecureAreaIsOpened() {
        assertPageIsOpened(secureAreaPage);
    }

    public void assertLogoutLinkIsVisible() {
        Assert.assertTrue(secureAreaPage.waitForLogoutLinkDisplayed(), "'Logout' link is not visible");
    }

    /**
     * Red flash message on the login page.
     */
    public void assertErrorMessageIsDisplayed(String expectedText) {
        assertFlashText(loginPage, expectedText);
    }

    /**
     * Green flash message on the secure area page.
     */
    public void assertSecureAreaSuccessMessageIsDisplayed(String expectedText) {
        assertFlashText(secureAreaPage, expectedText);
    }

    /**
     * Green flash message on the login page (e.g. after logout).
     */
    public void assertLoginPageSuccessMessageIsDisplayed(String expectedText) {
        assertFlashText(loginPage, expectedText);
    }

    private void assertFlashText(BaseAuthenticationPage page, String expectedText) {
        Assert.assertTrue(page.waitForFlashMessageDisplayed(), "Flash message is not displayed");
        String actualText = page.getFlashMessageText();
        Assert.assertTrue(actualText.contains(expectedText),
                "Flash message '%s' does not contain '%s'".formatted(actualText, expectedText));
    }
}
