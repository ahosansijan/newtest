package com.theinternet.steps;

import com.theinternet.constants.MainPageNavigation;
import com.theinternet.pages.MainPage;
import org.testng.Assert;

public class MainPageSteps extends BaseSteps {

    private final MainPage mainPage = new MainPage();

    public void openMainPage() {
        openPage(mainPage);
    }

    public void assertMainPageContent(String expectedTitle, String expectedHeadingPart) {
        Assert.assertEquals(mainPage.getTitle(), expectedTitle, "Unexpected page title");
        String heading = mainPage.getHeadingText();
        Assert.assertTrue(heading.contains(expectedHeadingPart),
                "Main heading '%s' does not contain '%s'".formatted(heading, expectedHeadingPart));
        Assert.assertTrue(mainPage.getExampleLinksCount() > 0, "List of example links is empty");
    }

    public void navigateTo(MainPageNavigation navigation) {
        mainPage.clickNavigationLink(navigation);
    }
}
