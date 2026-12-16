package com.theinternet.pages;

import aquality.selenium.elements.interfaces.IButton;
import aquality.selenium.elements.interfaces.ITextBox;
import com.theinternet.constants.PagePath;
import org.openqa.selenium.By;

import java.nio.file.Path;

public class FileUploadPage extends BasePage {

    private static final By FILE_INPUT_LOCATOR = By.id("file-upload");

    private final ITextBox txbFileInput = getElementFactory().getTextBox(FILE_INPUT_LOCATOR, "File input");
    private final IButton btnUpload = getElementFactory().getButton(By.id("file-submit"), "Upload");

    public FileUploadPage() {
        super(FILE_INPUT_LOCATOR, "File Upload page");
    }

    @Override
    protected PagePath getPath() {
        return PagePath.UPLOAD;
    }

    public void chooseFile(Path file) {
        txbFileInput.type(file.toAbsolutePath().toString());
    }

    public void clickUpload() {
        clickAndWaitForPageLoad(btnUpload);
    }
}
