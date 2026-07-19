package tests;

import org.junit.jupiter.api.Test;

import base.BaseTest;
import pages.LoginPage;
import pages.LearningInstancePage;

public class LearningInstanceTest extends BaseTest {

    @Test
    public void createLearningInstanceTest() {

        LoginPage loginPage = new LoginPage(page);
        LearningInstancePage learningPage = new LearningInstancePage(page);

        // Login
        loginPage.openWebsite();
        loginPage.login("example@gmail.com", "example");

        // Open Document Automation
        learningPage.openDocumentAutomation();

        // Create Learning Instance
        learningPage.createLearningInstance("Task");

        // Form Fields
        learningPage.addFormField("InvoiceNumber", "Invoice Number", 0);
        learningPage.addFormField("InvoiceDate", "Invoice Date", 1);

        // Table Fields
        learningPage.addTableField("Quantity", "Qty", 1);
        learningPage.addTableField("UnitPrice", "Unit Price", 3);

        // Field Rule
        learningPage.configureFieldRule();

        // Save
        learningPage.saveLearningInstance();

        // Verification
       
        learningPage.verifyLearningInstanceExists("Task");
    }
}