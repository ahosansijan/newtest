package com.theinternet.pages;

import aquality.selenium.elements.interfaces.IButton;
import aquality.selenium.elements.interfaces.ITextBox;
import com.theinternet.constants.PagePath;
import org.openqa.selenium.By;

public class LoginPage extends BaseAuthenticationPage {

    private final ITextBox txbUsername = getElementFactory().getTextBox(By.id("username"), "Username");
    private final ITextBox txbPassword = getElementFactory().getTextBox(By.id("password"), "Password");
    private final IButton btnLogin = getElementFactory().getButton(By.xpath("//form[@id='login']//button[@type='submit']"), "Login");

    public LoginPage() {
        super(By.id("login"), "Login page");
    }

    @Override
    protected PagePath getPath() {
        return PagePath.LOGIN;
    }

    public void enterUsername(String username) {
        txbUsername.clearAndType(username);
    }

    public void enterPassword(String password) {
        txbPassword.clearAndTypeSecret(password);
    }

    public String getUsernameValue() {
        return txbUsername.getValue();
    }

    public String getPasswordValue() {
        return txbPassword.getValue();
    }

    public void clickLogin() {
        btnLogin.click();
    }
}
