package com.theinternet.steps;

import com.theinternet.models.TestData.CheckboxData;
import com.theinternet.pages.CheckboxesPage;
import org.testng.Assert;

import java.util.List;

public class CheckboxesSteps extends BaseSteps {

    private final CheckboxesPage checkboxesPage = new CheckboxesPage();

    public void openCheckboxesPage() {
        openPage(checkboxesPage);
    }

    public void clickCheckboxes(List<CheckboxData> checkboxes) {
        checkboxes.forEach(checkbox -> checkboxesPage.clickCheckbox(checkbox.getNumber()));
    }

    public void assertInitialStates(List<CheckboxData> checkboxes) {
        assertStates(checkboxes, false);
    }

    public void assertInvertedStates(List<CheckboxData> checkboxes) {
        assertStates(checkboxes, true);
    }

    private void assertStates(List<CheckboxData> checkboxes, boolean inverted) {
        for (CheckboxData checkbox : checkboxes) {
            boolean expectedChecked = checkbox.isInitiallyChecked() != inverted;
            Assert.assertEquals(checkboxesPage.isCheckboxChecked(checkbox.getNumber()), expectedChecked,
                    "Checkbox %d should be %s".formatted(checkbox.getNumber(), expectedChecked ? "checked" : "unchecked"));
        }
    }
}
