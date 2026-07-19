package pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class TaskBotPage {

    private Page page;

    public TaskBotPage(Page page) {
        this.page = page;
    }

    // Click Automation
    public void clickAutomation() {

        assertThat(page.getByRole(
                AriaRole.LINK,
                new Page.GetByRoleOptions().setName("Automation").setExact(true)))
                .isVisible();

        page.getByRole(
                AriaRole.LINK,
                new Page.GetByRoleOptions().setName("Automation").setExact(true))
                .click();
    }

    // Create Task Bot
    public void createTaskBot() {

        page.getByRole(
                AriaRole.REGION,
                new Page.GetByRoleOptions().setName("Files and folders"))
                .getByLabel("Create")
                .click();

        page.getByRole(
                AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName(" Task Bot…"))
                .click();

        page.getByRole(
                AriaRole.TEXTBOX,
                new Page.GetByRoleOptions().setName("Name"))
                .fill("TaskBot");

        page.getByRole(
                AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Create & edit"))
                .click();
    }

    // Add Message Box using Quick Add
    public void addMessageBox() {

        page.waitForLoadState();

        // Verify Quick Add button
        assertThat(page.getByRole(
                AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Quick add")))
                .isVisible();

        page.getByRole(
                AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Quick add"))
                .click();

        // Verify Search Action textbox
        assertThat(page.getByRole(
                AriaRole.TEXTBOX,
                new Page.GetByRoleOptions().setName("Search an action")))
                .isVisible();

        page.getByRole(
                AriaRole.TEXTBOX,
                new Page.GetByRoleOptions().setName("Search an action"))
                .fill("message box");

        // Select Message Box action
        page.getByLabel("Message box")
                .locator("span")
                .first()
                .click();

        page.waitForTimeout(2000);

        // Verify Message editor is visible
        assertThat(page.getByRole(AriaRole.TEXTBOX).nth(2))
                .isVisible();

        // Enter message
        page.getByRole(AriaRole.TEXTBOX)
                .nth(2)
                .fill("Hello Automation Anywhere!");

        // Verify entered text is displayed
        assertThat(page.getByText("Hello Automation Anywhere!"))
                .isVisible();
    }
    // Save Bot
    public void saveBot() {

        // Verify Save button
        assertThat(page.getByRole(
                AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Save")))
                .isVisible();

        page.getByRole(
                AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Save"))
                .click();

        page.waitForTimeout(3000);
    }
}