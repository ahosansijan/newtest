package com.theinternet.steps;

import com.theinternet.pages.KeyPressesPage;
import org.openqa.selenium.Keys;
import org.testng.Assert;

public class KeyPressesSteps extends BaseSteps {

    private final KeyPressesPage keyPressesPage = new KeyPressesPage();

    public void openKeyPressesPage() {
        openPage(keyPressesPage);
    }

    public void focusInput() {
        keyPressesPage.focusInput();
    }

    public void pressKey(Keys key) {
        keyPressesPage.pressKey(key);
    }

    public void assertResultForKey(Keys key, String resultTemplate) {
        Assert.assertEquals(keyPressesPage.getResultText(), resultTemplate.formatted(key.name()),
                "Unexpected key press result");
    }
}
