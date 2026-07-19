package pages;

import base.BasePage;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class LoginPage extends BasePage {

    public LoginPage(Page page) {
        super(page);
    }

    public void openWebsite() {
        page.navigate("https://community.cloud.automationanywhere.digital/#/login?next=/index");
    }

    public void login(String username, String password) {

        page.getByRole(AriaRole.TEXTBOX,
                new Page.GetByRoleOptions().setName("Username"))
                .fill(username);

        page.getByRole(AriaRole.TEXTBOX,
                new Page.GetByRoleOptions().setName("Password"))
                .fill(password);

        page.getByRole(AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Log in"))
                .click();
    }
}
