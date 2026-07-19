package pages;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

import java.util.regex.Pattern;

import base.BasePage;

import com.microsoft.playwright.FrameLocator;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class LearningInstancePage extends BasePage {

    private FrameLocator frame;

    public LearningInstancePage(Page page) {
        super(page);
    }

    public void openDocumentAutomation() {

        page.waitForLoadState();

        assertThat(page.getByRole(
                AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("AI").setExact(true)))
                .isVisible();

        page.getByRole(
                AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("AI").setExact(true))
                .click();

        page.getByRole(
                AriaRole.LINK,
                new Page.GetByRoleOptions().setName("Document Automation"))
                .click();

        frame = page.frameLocator("iframe").first();

        assertThat(frame.getByRole(
                AriaRole.BUTTON,
                new FrameLocator.GetByRoleOptions()
                        .setName("Create Learning Instance")))
                .isVisible();
    }

    public void createLearningInstance(String name) {

        frame.getByRole(
                AriaRole.BUTTON,
                new FrameLocator.GetByRoleOptions()
                        .setName("Create Learning Instance"))
                .click();

        assertThat(frame.getByRole(
                AriaRole.TEXTBOX,
                new FrameLocator.GetByRoleOptions()
                        .setName("Name")))
                .isVisible();

        frame.getByRole(
                AriaRole.TEXTBOX,
                new FrameLocator.GetByRoleOptions()
                        .setName("Name"))
                .fill(name);

        frame.getByRole(
                AriaRole.BUTTON,
                new FrameLocator.GetByRoleOptions()
                        .setName(""))
                .first()
                .click();

        frame.locator("div")
                .filter(new Locator.FilterOptions()
                        .setHasText(Pattern.compile("^User-defined$")))
                .nth(1)
                .click();

        frame.getByRole(
                AriaRole.BUTTON,
                new FrameLocator.GetByRoleOptions()
                        .setName("Next"))
                .click();
    }

    public void addFormField(String fieldName,
                             String fieldLabel,
                             int typeIndex) {

        frame.locator("button")
                .filter(new Locator.FilterOptions()
                        .setHasText("Add a field"))
                .click();

        frame.getByRole(
                AriaRole.TEXTBOX,
                new FrameLocator.GetByRoleOptions()
                        .setName("Field name"))
                .fill(fieldName);

        frame.getByRole(
                AriaRole.TEXTBOX,
                new FrameLocator.GetByRoleOptions()
                        .setName("Field label"))
                .fill(fieldLabel);

        frame.getByRole(
                AriaRole.BUTTON,
                new FrameLocator.GetByRoleOptions()
                        .setName(""))
                .nth(1)
                .click();

        frame.locator(".rio-select-input-dropdown-option__control")
                .nth(typeIndex)
                .click();

        frame.getByRole(
                AriaRole.BUTTON,
                new FrameLocator.GetByRoleOptions()
                        .setName("Submit"))
                .click();
    }
   
 // =======================
 // TABLE FIELDS
 // =======================

 // =======================
 // TABLE FIELDS
 // =======================

 public void addTableField(String fieldName, String fieldLabel, int dataTypeIndex) {

     // Click Table Fields tab only if it isn't already selected
     if (!frame.getByRole(
             AriaRole.TAB,
             new FrameLocator.GetByRoleOptions().setName("Table fields"))
             .getAttribute("aria-selected")
             .equals("true")) {

         frame.getByRole(
                 AriaRole.TAB,
                 new FrameLocator.GetByRoleOptions().setName("Table fields"))
                 .click();
     }

     frame.locator("button")
             .filter(new Locator.FilterOptions().setHasText("Add a field"))
             .click();

     frame.getByRole(
             AriaRole.TEXTBOX,
             new FrameLocator.GetByRoleOptions().setName("Field name"))
             .fill(fieldName);

     frame.getByRole(
             AriaRole.TEXTBOX,
             new FrameLocator.GetByRoleOptions().setName("Field label"))
             .fill(fieldLabel);

     frame.getByRole(
             AriaRole.BUTTON,
             new FrameLocator.GetByRoleOptions().setName(""))
             .nth(1)
             .click();

     frame.locator("div")
             .filter(new Locator.FilterOptions()
                     .setHasText(Pattern.compile("^Number$")))
             .nth(dataTypeIndex)
             .click();

     frame.getByRole(
             AriaRole.BUTTON,
             new FrameLocator.GetByRoleOptions().setName("Submit"))
             .click();
 }

 // =======================
 // FIELD RULE
 // =======================

 public void configureFieldRule() {

     // Open Field Rules tab
     frame.getByRole(
             AriaRole.TAB,
             new FrameLocator.GetByRoleOptions().setName("Field Rules"))
             .click();

     // Add Rule
     frame.getByRole(
             AriaRole.BUTTON,
             new FrameLocator.GetByRoleOptions().setName("Add Rule"))
             .click();

     // Field Rule
     frame.getByRole(
             AriaRole.BUTTON,
             new FrameLocator.GetByRoleOptions().setName(" Field Rule"))
             .click();

     // Rule Type
     frame.getByLabel("data.ruleType")
             .getByRole(
                     AriaRole.BUTTON,
                     new Locator.GetByRoleOptions().setName(""))
             .click();

     // Equal To
     frame.getByText("equal to")
             .nth(1)
             .click();

     // Value
     frame.getByRole(
             AriaRole.TEXTBOX,
             new FrameLocator.GetByRoleOptions().setName("Starts with"))
             .fill("100");

     // Action Type
     frame.getByRole(
             AriaRole.TEXTBOX,
             new FrameLocator.GetByRoleOptions().setName("Select Action Type"))
             .click();

     frame.locator("div")
             .filter(new Locator.FilterOptions()
                     .setHasText(Pattern.compile("^set value$")))
             .nth(1)
             .click();

     // Action Value
     frame.getByRole(
             AriaRole.TEXTBOX,
             new FrameLocator.GetByRoleOptions().setName("Action Value"))
             .fill("verified");

     // Click outside to save
     frame.locator(".layer.domain-data-table > div").click();

     frame.getByText(
             "tableSelect required and optional fields for extraction.Field nameField")
             .click();
 }

 // =======================
 // SAVE
 // =======================

 public void saveLearningInstance() {

     frame.getByRole(
             AriaRole.BUTTON,
             new FrameLocator.GetByRoleOptions().setName("Create"))
             .click();
 }

 // =======================
 // VERIFY
 // =======================

 public void verifySuccess() {

     assertThat(frame.getByText("Learning Instance"))
             .isVisible();
 }

 public void verifyLearningInstanceExists(String instanceName) {

     assertThat(frame.getByText(instanceName))
             .isVisible();
 }
 }
