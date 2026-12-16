package com.theinternet.pages;

import aquality.selenium.elements.interfaces.ICheckBox;
import com.theinternet.constants.PagePath;
import org.openqa.selenium.By;

public class CheckboxesPage extends BasePage {

    private static final String CHECKBOX_TEMPLATE = "//form[@id='checkboxes']/input[@type='checkbox'][%d]";

    public CheckboxesPage() {
        super(By.id("checkboxes"), "Checkboxes page");
    }

    @Override
    protected PagePath getPath() {
        return PagePath.CHECKBOXES;
    }

    public boolean isCheckboxChecked(int number) {
        return getCheckbox(number).isChecked();
    }

    public void clickCheckbox(int number) {
        getCheckbox(number).click();
    }

    private ICheckBox getCheckbox(int number) {
        return getElementFactory().getCheckBox(By.xpath(String.format(CHECKBOX_TEMPLATE, number)),
                "Checkbox " + number);
    }
}
