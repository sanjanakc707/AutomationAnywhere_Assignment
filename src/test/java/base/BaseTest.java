package base;

import org.junit.jupiter.api.*;

import com.microsoft.playwright.*;

public class BaseTest {

    protected Playwright playwright;
    protected Browser browser;
    protected BrowserContext context;
    protected Page page;

    @BeforeEach
    public void setup() {

        playwright = Playwright.create();

        browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions()
                        .setHeadless(false)
        );

        context = browser.newContext();
        page = context.newPage();
    }

    @AfterEach
    public void tearDown() throws InterruptedException {

        // Keep browser open for 30 seconds
        Thread.sleep(30000);

        browser.close();
        playwright.close();
    }
}
