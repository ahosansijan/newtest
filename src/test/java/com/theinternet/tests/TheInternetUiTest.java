package com.theinternet.tests;

import com.theinternet.constants.MainPageNavigation;
import com.theinternet.models.TestData;
import com.theinternet.models.UserData;
import com.theinternet.steps.AddRemoveElementsSteps;
import com.theinternet.steps.BrokenImagesSteps;
import com.theinternet.steps.CheckboxesSteps;
import com.theinternet.steps.DragAndDropSteps;
import com.theinternet.steps.DropdownSteps;
import com.theinternet.steps.DynamicControlsSteps;
import com.theinternet.steps.DynamicLoadingSteps;
import com.theinternet.steps.FileUploadSteps;
import com.theinternet.steps.HoversSteps;
import com.theinternet.steps.JavaScriptAlertsSteps;
import com.theinternet.steps.KeyPressesSteps;
import com.theinternet.steps.LoginSteps;
import com.theinternet.steps.MainPageSteps;
import com.theinternet.steps.NestedFramesSteps;
import com.theinternet.steps.TablesSteps;
import com.theinternet.steps.WindowsSteps;
import com.theinternet.utils.TestDataReader;
import org.openqa.selenium.Keys;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.nio.file.Path;

/**
 * Test Assignment: UI Automation (steps 1-20).
 * The host comes from env.json / environment/&lt;env&gt;.json, test data from testdata/*.json.
 * The steps run in one test, in the order of the assignment; each private method covers one page.
 */
public class TheInternetUiTest extends BaseTest {

    private final MainPageSteps mainPageSteps = new MainPageSteps();
    private final LoginSteps loginSteps = new LoginSteps();
    private final CheckboxesSteps checkboxesSteps = new CheckboxesSteps();
    private final DropdownSteps dropdownSteps = new DropdownSteps();
    private final AddRemoveElementsSteps addRemoveElementsSteps = new AddRemoveElementsSteps();
    private final DynamicLoadingSteps dynamicLoadingSteps = new DynamicLoadingSteps();
    private final DynamicControlsSteps dynamicControlsSteps = new DynamicControlsSteps();
    private final JavaScriptAlertsSteps javaScriptAlertsSteps = new JavaScriptAlertsSteps();
    private final NestedFramesSteps nestedFramesSteps = new NestedFramesSteps();
    private final WindowsSteps windowsSteps = new WindowsSteps();
    private final HoversSteps hoversSteps = new HoversSteps();
    private final DragAndDropSteps dragAndDropSteps = new DragAndDropSteps();
    private final KeyPressesSteps keyPressesSteps = new KeyPressesSteps();
    private final TablesSteps tablesSteps = new TablesSteps();
    private final FileUploadSteps fileUploadSteps = new FileUploadSteps();
    private final BrokenImagesSteps brokenImagesSteps = new BrokenImagesSteps();

    private UserData userData;
    private TestData testData;

    @BeforeClass
    public void loadTestData() {
        userData = TestDataReader.getUserData();
        testData = TestDataReader.getTestData();
    }

    @Test(description = "UI Automation test case: the-internet.herokuapp.com, steps 1-20")
    public void uiAutomationTestCase() {
        verifyMainPage();
        verifyFormAuthentication();
        verifyCheckboxes();
        verifyDropdown();
        verifyAddRemoveElements();
        verifyDynamicLoading();
        verifyDynamicControls();
        verifyJavaScriptAlerts();
        verifyNestedFrames();
        verifyWindows();
        verifyHovers();
        verifyDragAndDrop();
        verifyKeyPresses();
        verifyTables();
        verifyFileUpload();
        verifyBrokenImages();
    }

    private void verifyMainPage() {
        logStep("Open the main page (the browser window is maximized in setup)");
        TestData.MainPageData mainPageData = testData.getMainPage();
        mainPageSteps.openMainPage();
        mainPageSteps.assertMainPageContent(mainPageData.getTitle(), mainPageData.getHeading());
    }

    private void verifyFormAuthentication() {
        TestData.LoginData loginData = testData.getLogin();

        logStep("Follow 'Form Authentication' and log in with an invalid password");
        mainPageSteps.navigateTo(MainPageNavigation.FORM_AUTHENTICATION);
        loginSteps.assertLoginPageIsOpened();
        loginSteps.login(userData.getUsername(), userData.getInvalidPassword());
        loginSteps.assertLoginPageIsOpened();
        loginSteps.assertErrorMessageIsDisplayed(loginData.getInvalidPasswordMessage());

        logStep("Clear the fields and log in with valid credentials");
        loginSteps.login(userData.getUsername(), userData.getPassword());
        loginSteps.assertSecureAreaIsOpened();
        loginSteps.assertSecureAreaSuccessMessageIsDisplayed(loginData.getLoginSuccessMessage());
        loginSteps.assertLogoutLinkIsVisible();

        logStep("Log out");
        loginSteps.logout();
        loginSteps.assertLoginPageIsOpened();
        loginSteps.assertLoginPageSuccessMessageIsDisplayed(loginData.getLogoutMessage());
    }

    private void verifyCheckboxes() {
        logStep("Check and invert the checkboxes");
        checkboxesSteps.openCheckboxesPage();
        checkboxesSteps.assertInitialStates(testData.getCheckboxes());
        checkboxesSteps.clickCheckboxes(testData.getCheckboxes());
        checkboxesSteps.assertInvertedStates(testData.getCheckboxes());
    }

    private void verifyDropdown() {
        logStep("Select an option in the dropdown");
        TestData.DropdownData dropdownData = testData.getDropdown();
        dropdownSteps.openDropdownPage();
        dropdownSteps.selectOption(dropdownData.getOptionText());
        dropdownSteps.assertSelectedOption(dropdownData.getOptionText(), dropdownData.getOptionValue());
        dropdownSteps.assertOptionIsDisabled(dropdownData.getDisabledOptionText());
    }

    private void verifyAddRemoveElements() {
        logStep("Add elements and delete some of them");
        TestData.AddRemoveElementsData addRemoveElementsData = testData.getAddRemoveElements();
        addRemoveElementsSteps.openAddRemoveElementsPage();
        addRemoveElementsSteps.addElements(addRemoveElementsData.getAddCount());
        addRemoveElementsSteps.assertDeleteButtonsCount(addRemoveElementsData.getAddCount());
        addRemoveElementsSteps.deleteElements(addRemoveElementsData.getDeleteCount());
        addRemoveElementsSteps.assertDeleteButtonsCount(addRemoveElementsData.getAddCount() - addRemoveElementsData.getDeleteCount());
    }

    private void verifyDynamicLoading() {
        logStep("Start dynamic loading and wait for the result");
        dynamicLoadingSteps.openDynamicLoadingPage();
        dynamicLoadingSteps.clickStart();
        dynamicLoadingSteps.assertLoadingIndicatorAppearsAndDisappears();
        dynamicLoadingSteps.assertResultText(testData.getDynamicLoading().getResultText());
    }

    private void verifyDynamicControls() {
        logStep("Remove the checkbox, enable the input and type into it");
        TestData.DynamicControlsData dynamicControlsData = testData.getDynamicControls();
        dynamicControlsSteps.openDynamicControlsPage();
        dynamicControlsSteps.removeCheckbox();
        dynamicControlsSteps.assertCheckboxIsRemoved(dynamicControlsData.getRemovedMessage());
        dynamicControlsSteps.enableInput();
        dynamicControlsSteps.assertInputIsEnabled(dynamicControlsData.getEnabledMessage());
        dynamicControlsSteps.typeIntoInput(dynamicControlsData.getInputText());
        dynamicControlsSteps.assertInputValue(dynamicControlsData.getInputText());
    }

    private void verifyJavaScriptAlerts() {
        TestData.JavaScriptAlertsData javaScriptAlertsData = testData.getJavaScriptAlerts();

        logStep("Accept the JS Alert");
        javaScriptAlertsSteps.openJavaScriptAlertsPage();
        javaScriptAlertsSteps.acceptJsAlertWithText(javaScriptAlertsData.getAlertText());
        javaScriptAlertsSteps.assertResult(javaScriptAlertsData.getAlertResult());

        logStep("Cancel the JS Confirm");
        javaScriptAlertsSteps.dismissJsConfirmWithText(javaScriptAlertsData.getConfirmText());
        javaScriptAlertsSteps.assertResult(javaScriptAlertsData.getConfirmCancelResult());

        logStep("Enter text into the JS Prompt and confirm");
        javaScriptAlertsSteps.acceptJsPromptWithText(javaScriptAlertsData.getPromptInput());
        javaScriptAlertsSteps.assertPromptResult(javaScriptAlertsData.getPromptInput(), javaScriptAlertsData.getPromptResultTemplate());
    }

    private void verifyNestedFrames() {
        logStep("Read the texts of the nested frames");
        TestData.NestedFramesData nestedFramesData = testData.getNestedFrames();
        nestedFramesSteps.openNestedFramesPage();
        nestedFramesSteps.assertMiddleFrameText(nestedFramesData.getMiddleFrameText());
        nestedFramesSteps.assertBottomFrameText(nestedFramesData.getBottomFrameText());
    }

    private void verifyWindows() {
        logStep("Open a new tab, close it and return to the original tab");
        TestData.WindowsData windowsData = testData.getWindows();
        windowsSteps.openWindowsPage();
        String originalTabHandle = windowsSteps.openNewTabAndSwitchToIt();
        windowsSteps.assertTabsCount(windowsData.getTabsAfterOpening());
        windowsSteps.assertNewWindowHeading(windowsData.getNewWindowHeading());
        windowsSteps.closeCurrentTabAndSwitchTo(originalTabHandle);
        windowsSteps.assertTabsCount(windowsData.getTabsAfterClosing());
        windowsSteps.assertTabIsActive(originalTabHandle, windowsData.getOriginalHeading());
    }

    private void verifyHovers() {
        logStep("Hover over the avatar");
        TestData.HoversData hoversData = testData.getHovers();
        hoversSteps.openHoversPage();
        hoversSteps.assertCaptionIsNotDisplayed(hoversData.getAvatarNumber());
        hoversSteps.hoverOverAvatar(hoversData.getAvatarNumber());
        hoversSteps.assertCaptionIsDisplayed(hoversData.getAvatarNumber(), hoversData.getCaptionName(), hoversData.getProfileLinkText());
    }

    private void verifyDragAndDrop() {
        logStep("Drag block A onto block B");
        TestData.DragAndDropData dragAndDrop = testData.getDragAndDrop();
        dragAndDropSteps.openDragAndDropPage();
        dragAndDropSteps.assertBlocksOrder(dragAndDrop.getInitialOrder());
        dragAndDropSteps.dragBlockAToBlockB();
        dragAndDropSteps.assertBlocksSwapped(dragAndDrop.getInitialOrder());
    }

    private void verifyKeyPresses() {
        logStep("Press keys in the input field");
        TestData.KeyPressesData keyPressesData = testData.getKeyPresses();
        keyPressesSteps.openKeyPressesPage();
        keyPressesSteps.focusInput();
        for (Keys key : keyPressesData.getKeys()) {
            keyPressesSteps.pressKey(key);
            keyPressesSteps.assertResultForKey(key, keyPressesData.getResultTemplate());
        }
    }

    private void verifyTables() {
        logStep("Check a row of table 'Example 1' and sort it");
        TestData.TablesData tablesData = testData.getTables();
        tablesSteps.openTablesPage();
        tablesSteps.assertRowByLastName(tablesData.getLastName(), tablesData.getFirstName(), tablesData.getEmail(), tablesData.getDue());
        tablesSteps.sortByColumn(tablesData.getSortColumn());
        tablesSteps.assertColumnValuesSorted(tablesData.getSortColumn(), tablesData.getSortedLastNames());
    }

    private void verifyFileUpload() {
        logStep("Upload a file");
        TestData.FileUploadData fileUploadData = testData.getFileUpload();
        Path uploadFile = TestDataReader.getTestDataFile(fileUploadData.getFileName());
        fileUploadSteps.openFileUploadPage();
        fileUploadSteps.uploadFile(uploadFile);
        fileUploadSteps.assertFileIsUploaded(fileUploadData.getUploadedHeading(), fileUploadData.getFileName());
    }

    private void verifyBrokenImages() {
        logStep("Find broken images and take a screenshot");
        TestData.BrokenImagesData brokenImages = testData.getBrokenImages();
        brokenImagesSteps.openBrokenImagesPage();
        brokenImagesSteps.assertImagesCount(brokenImages.getTotalImages());
        brokenImagesSteps.assertBrokenImagesCount(brokenImages.getBrokenImages());
        Path screenshot = brokenImagesSteps.takeScreenshot(brokenImages.getScreenshotName());
        brokenImagesSteps.assertScreenshotIsSaved(screenshot);
    }
}
