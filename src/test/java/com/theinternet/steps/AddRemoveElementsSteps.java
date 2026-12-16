package com.theinternet.steps;

import com.theinternet.pages.AddRemoveElementsPage;
import org.testng.Assert;

public class AddRemoveElementsSteps extends BaseSteps {

    private final AddRemoveElementsPage addRemoveElementsPage = new AddRemoveElementsPage();

    public void openAddRemoveElementsPage() {
        openPage(addRemoveElementsPage);
    }

    public void addElements(int count) {
        for (int i = 0; i < count; i++) {
            addRemoveElementsPage.clickAddElement();
        }
    }

    public void deleteElements(int count) {
        for (int i = 0; i < count; i++) {
            addRemoveElementsPage.deleteFirstElement();
        }
    }

    public void assertDeleteButtonsCount(int expectedCount) {
        Assert.assertEquals(addRemoveElementsPage.getDeleteButtonsCount(), expectedCount,
                "Unexpected number of 'Delete' buttons");
    }
}
