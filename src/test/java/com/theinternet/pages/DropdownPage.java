package com.theinternet.pages;

import aquality.selenium.core.elements.ElementState;
import aquality.selenium.elements.interfaces.IComboBox;
import aquality.selenium.elements.interfaces.ILabel;
import com.theinternet.constants.PagePath;
import org.openqa.selenium.By;

public class DropdownPage extends BasePage {

    private static final By DROPDOWN_LOCATOR = By.id("dropdown");
    private static final String OPTION_XPATH_TEMPLATE = "//select[@id='dropdown']/option[normalize-space()='%s']";

    private final IComboBox cmbDropdown = getElementFactory().getComboBox(DROPDOWN_LOCATOR, "Dropdown");

    public DropdownPage() {
        super(DROPDOWN_LOCATOR, "Dropdown page");
    }

    @Override
    protected PagePath getPath() {
        return PagePath.DROPDOWN;
    }

    public void selectOption(String optionText) {
        cmbDropdown.selectByText(optionText);
    }

    public String getSelectedText() {
        return cmbDropdown.getSelectedText();
    }

    public String getSelectedValue() {
        return cmbDropdown.getSelectedValue();
    }

    public boolean isOptionEnabled(String optionText) {
        ILabel option = getElementFactory().getLabel(By.xpath(OPTION_XPATH_TEMPLATE.formatted(optionText)),
                "'%s' option".formatted(optionText), ElementState.EXISTS_IN_ANY_STATE);
        return option.state().isEnabled();
    }
}
