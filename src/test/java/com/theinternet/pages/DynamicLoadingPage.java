package com.theinternet.pages;

import aquality.selenium.elements.interfaces.IButton;
import aquality.selenium.elements.interfaces.ILabel;
import com.theinternet.constants.PagePath;
import org.openqa.selenium.By;

/**
 * Dynamic Loading, Example 1: element on page that is hidden.
 */
public class DynamicLoadingPage extends BasePage {

    private static final By START_SECTION_LOCATOR = By.id("start");

    private final IButton btnStart = getElementFactory().getButton(By.xpath("//div[@id='start']/button"), "Start");
    private final ILabel lblLoading = getElementFactory().getLabel(By.id("loading"), "Loading indicator");
    private final ILabel lblResult = getElementFactory().getLabel(By.xpath("//div[@id='finish']/h4"), "Result");

    public DynamicLoadingPage() {
        super(START_SECTION_LOCATOR, "Dynamic Loading page");
    }

    @Override
    protected PagePath getPath() {
        return PagePath.DYNAMIC_LOADING_EXAMPLE_1;
    }

    public void clickStart() {
        btnStart.click();
    }

    public boolean waitForLoadingIndicatorDisplayed() {
        return lblLoading.state().waitForDisplayed();
    }

    public boolean waitForLoadingIndicatorDisappeared() {
        return lblLoading.state().waitForNotDisplayed();
    }

    public boolean waitForResultDisplayed() {
        return lblResult.state().waitForDisplayed();
    }

    public String getResultText() {
        return lblResult.getText();
    }
}
