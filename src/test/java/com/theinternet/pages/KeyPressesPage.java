package com.theinternet.pages;

import aquality.selenium.elements.interfaces.ILabel;
import aquality.selenium.elements.interfaces.ITextBox;
import com.theinternet.constants.PagePath;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;

public class KeyPressesPage extends BasePage {

    private static final By TARGET_INPUT_LOCATOR = By.id("target");

    private final ITextBox txbTarget = getElementFactory().getTextBox(TARGET_INPUT_LOCATOR, "Key input");
    private final ILabel lblResult = getElementFactory().getLabel(By.id("result"), "Result");

    public KeyPressesPage() {
        super(TARGET_INPUT_LOCATOR, "Key Presses page");
    }

    @Override
    protected PagePath getPath() {
        return PagePath.KEY_PRESSES;
    }

    public void focusInput() {
        txbTarget.click();
    }

    public void pressKey(Keys key) {
        txbTarget.sendKeys(key);
    }

    public String getResultText() {
        return lblResult.getText();
    }
}
