package com.theinternet.pages;

import aquality.selenium.elements.interfaces.IButton;
import aquality.selenium.elements.interfaces.ICheckBox;
import aquality.selenium.elements.interfaces.ILabel;
import aquality.selenium.elements.interfaces.ITextBox;
import com.theinternet.constants.PagePath;
import org.openqa.selenium.By;

public class DynamicControlsPage extends BasePage {

    private static final String CHECKBOX_SECTION_XPATH = "//form[@id='checkbox-example']";
    private static final String INPUT_SECTION_XPATH = "//form[@id='input-example']";
    private static final String MESSAGE_XPATH = "/p[@id='message']";

    private final IButton btnRemove = getElementFactory().getButton(
            By.xpath(CHECKBOX_SECTION_XPATH + "/button[normalize-space()='Remove']"), "Remove");
    private final ICheckBox chbCheckbox = getElementFactory().getCheckBox(
            By.xpath(CHECKBOX_SECTION_XPATH + "//input[@type='checkbox']"), "A checkbox");
    private final ILabel lblCheckboxMessage = getElementFactory().getLabel(
            By.xpath(CHECKBOX_SECTION_XPATH + MESSAGE_XPATH), "Checkbox section message");

    private final IButton btnEnable = getElementFactory().getButton(
            By.xpath(INPUT_SECTION_XPATH + "/button[normalize-space()='Enable']"), "Enable");
    private final ITextBox txbInput = getElementFactory().getTextBox(
            By.xpath(INPUT_SECTION_XPATH + "/input[@type='text']"), "Input field");
    private final ILabel lblInputMessage = getElementFactory().getLabel(
            By.xpath(INPUT_SECTION_XPATH + MESSAGE_XPATH), "Input section message");

    public DynamicControlsPage() {
        super(By.xpath(CHECKBOX_SECTION_XPATH), "Dynamic Controls page");
    }

    @Override
    protected PagePath getPath() {
        return PagePath.DYNAMIC_CONTROLS;
    }

    public void clickRemove() {
        btnRemove.click();
    }

    public boolean waitForCheckboxRemoved() {
        return chbCheckbox.state().waitForNotExist();
    }

    public String getCheckboxMessage() {
        return lblCheckboxMessage.getText();
    }

    public void clickEnable() {
        btnEnable.click();
    }

    public boolean waitForInputEnabled() {
        return txbInput.state().waitForEnabled();
    }

    public void typeIntoInput(String text) {
        txbInput.clearAndType(text);
    }

    public String getInputValue() {
        return txbInput.getValue();
    }

    public String getInputMessage() {
        return lblInputMessage.getText();
    }
}
