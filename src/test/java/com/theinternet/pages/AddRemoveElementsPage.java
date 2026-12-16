package com.theinternet.pages;

import aquality.selenium.elements.ElementType;
import aquality.selenium.elements.interfaces.IButton;
import com.theinternet.constants.PagePath;
import org.openqa.selenium.By;

import java.util.List;

public class AddRemoveElementsPage extends BasePage {

    private static final By ADD_ELEMENT_BUTTON_LOCATOR = By.xpath("//button[normalize-space()='Add Element']");
    private static final By DELETE_BUTTONS_LOCATOR = By.xpath("//div[@id='elements']/button[normalize-space()='Delete']");

    private final IButton btnAddElement = getElementFactory().getButton(ADD_ELEMENT_BUTTON_LOCATOR, "Add Element");

    public AddRemoveElementsPage() {
        super(ADD_ELEMENT_BUTTON_LOCATOR, "Add/Remove Elements page");
    }

    @Override
    protected PagePath getPath() {
        return PagePath.ADD_REMOVE_ELEMENTS;
    }

    public void clickAddElement() {
        btnAddElement.click();
    }

    public int getDeleteButtonsCount() {
        return getDeleteButtons().size();
    }

    /**
     * Clicks the first "Delete" button on the page. Fails with a descriptive error if there is none.
     */
    public void deleteFirstElement() {
        getDeleteButtons().get(0).click();
    }

    private List<IButton> getDeleteButtons() {
        return getElementFactory().findElements(DELETE_BUTTONS_LOCATOR, "Delete", ElementType.BUTTON);
    }
}
