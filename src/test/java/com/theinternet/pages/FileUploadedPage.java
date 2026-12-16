package com.theinternet.pages;

import com.theinternet.constants.PagePath;
import com.theinternet.pages.components.ExampleHeading;
import org.openqa.selenium.By;

/**
 * Result page shown after a file is uploaded. It has the same path as the upload page.
 */
public class FileUploadedPage extends BasePage {

    private final ExampleHeading heading = new ExampleHeading();

    public FileUploadedPage() {
        super(By.id("uploaded-files"), "File Uploaded page");
    }

    @Override
    protected PagePath getPath() {
        return PagePath.UPLOAD;
    }

    public String getHeadingText() {
        return heading.getText();
    }

    public String getUploadedFileName() {
        return getFormLabel().getText().trim();
    }
}
