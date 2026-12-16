package com.theinternet.tests;

import aquality.selenium.browser.AqualityServices;
import com.theinternet.utils.ScreenshotUtils;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public abstract class BaseTest {

    private static final String FAILED_SCREENSHOT_PREFIX = "FAILED_";

    private int stepNumber;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        stepNumber = 0;
        AqualityServices.getBrowser().maximize();
    }

    /**
     * Logs the start of the next test step; steps are numbered automatically.
     */
    protected void logStep(String description) {
        stepNumber++;
        AqualityServices.getLogger().info("========== Step %d: %s ==========".formatted(stepNumber, description));
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        if (!AqualityServices.isBrowserStarted()) {
            return;
        }
        if (result.getStatus() == ITestResult.FAILURE) {
            takeFailureScreenshot(result.getMethod().getMethodName());
        }
        AqualityServices.getBrowser().quit();
    }

    private void takeFailureScreenshot(String testName) {
        try {
            ScreenshotUtils.takeScreenshot(FAILED_SCREENSHOT_PREFIX + testName);
        } catch (RuntimeException e) {
            AqualityServices.getLogger().warn("Could not take a screenshot of the failure: " + e);
            AqualityServices.getLogger().debug("Screenshot failure details", e);
        }
    }
}
