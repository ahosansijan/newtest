package com.theinternet.steps;

import com.theinternet.pages.DynamicControlsPage;
import org.testng.Assert;

public class DynamicControlsSteps extends BaseSteps {

    private final DynamicControlsPage dynamicControlsPage = new DynamicControlsPage();

    public void openDynamicControlsPage() {
        openPage(dynamicControlsPage);
    }

    public void removeCheckbox() {
        dynamicControlsPage.clickRemove();
    }

    public void enableInput() {
        dynamicControlsPage.clickEnable();
    }

    public void typeIntoInput(String text) {
        dynamicControlsPage.typeIntoInput(text);
    }

    public void assertCheckboxIsRemoved(String expectedMessage) {
        Assert.assertTrue(dynamicControlsPage.waitForCheckboxRemoved(), "Checkbox was not removed");
        Assert.assertEquals(dynamicControlsPage.getCheckboxMessage(), expectedMessage,
                "Unexpected message in the checkbox section");
    }

    public void assertInputIsEnabled(String expectedMessage) {
        Assert.assertTrue(dynamicControlsPage.waitForInputEnabled(), "Input field was not enabled");
        Assert.assertEquals(dynamicControlsPage.getInputMessage(), expectedMessage,
                "Unexpected message in the input section");
    }

    public void assertInputValue(String expectedValue) {
        Assert.assertEquals(dynamicControlsPage.getInputValue(), expectedValue, "Unexpected input field value");
    }
}
