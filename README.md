# The Internet – UI Automation

Automated version of the "Test Assignment: UI Automation" test case (20 steps) for
https://the-internet.herokuapp.com, built with
[Aquality Selenium](https://github.com/aquality-automation/aquality-selenium-java) and TestNG
using the Page Object Model and a steps layer.

## Requirements
- JDK 17
- Maven 3.8+
- Google Chrome (Selenium Manager downloads a matching ChromeDriver automatically)

## Project structure
```
src/test/java/com/theinternet
├── constants/      Enums instead of hard-coded strings: PagePath (/checkboxes, ...),
│                   MainPageNavigation (main page links), TableColumn (table headers)
├── models/         Lombok models the JSON files are read into: Env, EnvData, UserData, TestData
├── pages/          Page objects (extend aquality Form via BasePage), one per page
│   └── components/ Reusable parts of pages (ExampleHeading)
├── steps/          Steps classes: business actions + assertions on top of page objects
├── tests/          BaseTest (browser teardown, failure screenshot) and TheInternetUiTest
└── utils/          JsonUtils (Gson), EnvDataReader, TestDataReader, ResourceUtils, ScreenshotUtils, BrowserTabs
src/test/resources
├── env.json                  Which environment to use, e.g. {"env": "prod"}
├── environment/prod.json     Environment config: base url
├── testdata/userData.json    Credentials
├── testdata/testData.json    Inputs and expected results for steps 1-20
├── testdata/test_upload.txt  File uploaded in step 19
├── settings.json             Aquality settings (Chrome, headed)
├── settings.headless.json    Same, but headless 1920x1080 (for CI)
├── testng.xml                Suite
└── js/dragAndDrop.js         HTML5 drag-and-drop simulation (step 16)
```

## Configuration and test data
- Page URLs are built from the `url` in `environment/<env>.json` plus a `PagePath` constant
  (paths have no leading "/"), e.g. `https://the-internet.herokuapp.com/` + `checkboxes`.
- To add an environment, create `environment/<name>.json` and set `"env": "<name>"` in `env.json`,
  or pass it on the command line: `mvn clean test -Denv=<name>`.
- All JSON and other resource files are loaded from the test classpath, so the tests do not
  depend on the working directory. Waits use Aquality's timeouts from `settings.json`.
- A page counts as opened when its unique (structural) element is displayed and the browser is on
  the page's `PagePath`. Expected texts live only in `testdata/testData.json`.
- `settings.headless.json` is a full copy of `settings.json` with headless start arguments,
  because Aquality loads a profile as a whole file. Keep the two files in sync.

## Running
Headed Chrome:
```bash
mvn clean test
```
Headless (CI):
```bash
mvn clean test -Dprofile=headless
```

Results: `target/surefire-reports`. Screenshots (step 20, and any failure): `target/screenshots`
(change with `-DscreenshotsDir=<folder>`).

## Notes
- Chrome's password manager / leaked-password bubble is disabled in `settings.json`
  (`credentials_enable_service`, `profile.password_manager_*`). Otherwise the bubble shown after
  logging in with `tomsmith / SuperSecretPassword!` swallows clicks, and "Logout" (step 4) does nothing.
- Step 16: the page uses HTML5 drag-and-drop, which Selenium's Actions API cannot trigger in
  Chromium, so the drag events are dispatched with JavaScript (`js/dragAndDrop.js`).
- Step 13: Aquality has no frame API, so `NestedFramesPage` switches frames with the WebDriver
  and always returns to the main document.
- Step 20: an image is considered broken when the browser could not load it (`naturalWidth == 0`).
