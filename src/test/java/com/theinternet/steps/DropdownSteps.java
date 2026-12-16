package com.theinternet.steps;

import com.theinternet.pages.DropdownPage;
import org.testng.Assert;

public class DropdownSteps extends BaseSteps {

    private final DropdownPage dropdownPage = new DropdownPage();

    public void openDropdownPage() {
        openPage(dropdownPage);
    }

    public void selectOption(String optionText) {
        dropdownPage.selectOption(optionText);
    }

    public void assertSelectedOption(String expectedText, String expectedValue) {
        Assert.assertEquals(dropdownPage.getSelectedText(), expectedText, "Unexpected selected option text");
        Assert.assertEquals(dropdownPage.getSelectedValue(), expectedValue, "Unexpected selected option value");
    }

    public void assertOptionIsDisabled(String optionText) {
        Assert.assertFalse(dropdownPage.isOptionEnabled(optionText), "Option '%s' should be disabled".formatted(optionText));
    }
}
