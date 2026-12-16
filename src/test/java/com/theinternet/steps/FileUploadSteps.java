package com.theinternet.steps;

import com.theinternet.pages.FileUploadPage;
import com.theinternet.pages.FileUploadedPage;
import org.testng.Assert;

import java.nio.file.Path;

public class FileUploadSteps extends BaseSteps {

    private final FileUploadPage fileUploadPage = new FileUploadPage();
    private final FileUploadedPage fileUploadedPage = new FileUploadedPage();

    public void openFileUploadPage() {
        openPage(fileUploadPage);
    }

    public void uploadFile(Path file) {
        fileUploadPage.chooseFile(file);
        fileUploadPage.clickUpload();
    }

    public void assertFileIsUploaded(String expectedHeading, String expectedFileName) {
        assertPageIsOpened(fileUploadedPage);
        Assert.assertEquals(fileUploadedPage.getHeadingText(), expectedHeading, "Unexpected heading");
        Assert.assertEquals(fileUploadedPage.getUploadedFileName(), expectedFileName, "Unexpected uploaded file name");
    }
}
