package tests;

import base.BaseTest;
import org.junit.jupiter.api.Test;

import pages.LoginPage;
import pages.TaskBotPage;

public class TaskBotTest extends BaseTest {

    @Test
    public void verifyTaskBotCreation() {

        LoginPage login = new LoginPage(page);

        login.openWebsite();

        login.login(
        		"example@gmail.com", "example");

        TaskBotPage bot = new TaskBotPage(page);

        bot.clickAutomation();

        bot.createTaskBot();

        bot.addMessageBox();

        bot.saveBot();

    }

}