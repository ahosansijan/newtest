package com.theinternet.models;

import com.theinternet.constants.TableColumn;
import lombok.Getter;
import org.openqa.selenium.Keys;

import java.util.List;

/**
 * Test data and expected results of the UI test case, read from testdata/testData.json.
 */
@Getter
public class TestData {
    private MainPageData mainPage;
    private LoginData login;
    private List<CheckboxData> checkboxes;
    private DropdownData dropdown;
    private AddRemoveElementsData addRemoveElements;
    private DynamicLoadingData dynamicLoading;
    private DynamicControlsData dynamicControls;
    private JavaScriptAlertsData javaScriptAlerts;
    private NestedFramesData nestedFrames;
    private WindowsData windows;
    private HoversData hovers;
    private DragAndDropData dragAndDrop;
    private KeyPressesData keyPresses;
    private TablesData tables;
    private FileUploadData fileUpload;
    private BrokenImagesData brokenImages;

    @Getter
    public static class MainPageData {
        private String title;
        private String heading;
    }

    @Getter
    public static class LoginData {
        private String invalidPasswordMessage;
        private String loginSuccessMessage;
        private String logoutMessage;
    }

    @Getter
    public static class CheckboxData {
        private int number;
        private boolean initiallyChecked;
    }

    @Getter
    public static class DropdownData {
        private String optionText;
        private String optionValue;
        private String disabledOptionText;
    }

    @Getter
    public static class AddRemoveElementsData {
        private int addCount;
        private int deleteCount;
    }

    @Getter
    public static class DynamicLoadingData {
        private String resultText;
    }

    @Getter
    public static class DynamicControlsData {
        private String removedMessage;
        private String enabledMessage;
        private String inputText;
    }

    @Getter
    public static class JavaScriptAlertsData {
        private String alertText;
        private String alertResult;
        private String confirmText;
        private String confirmCancelResult;
        private String promptInput;
        private String promptResultTemplate;
    }

    @Getter
    public static class NestedFramesData {
        private String middleFrameText;
        private String bottomFrameText;
    }

    @Getter
    public static class WindowsData {
        private String originalHeading;
        private String newWindowHeading;
        private int tabsAfterOpening;
        private int tabsAfterClosing;
    }

    @Getter
    public static class HoversData {
        private int avatarNumber;
        private String captionName;
        private String profileLinkText;
    }

    @Getter
    public static class DragAndDropData {
        private List<String> initialOrder;
    }

    @Getter
    public static class KeyPressesData {
        private List<Keys> keys;
        private String resultTemplate;
    }

    @Getter
    public static class TablesData {
        private TableColumn sortColumn;
        private String lastName;
        private String firstName;
        private String email;
        private String due;
        private List<String> sortedLastNames;
    }

    @Getter
    public static class FileUploadData {
        private String fileName;
        private String uploadedHeading;
    }

    @Getter
    public static class BrokenImagesData {
        private int totalImages;
        private int brokenImages;
        private String screenshotName;
    }
}
