package com.automation.hooks;

import com.automation.utils.ConfigManager;
import com.microsoft.playwright.*;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class CucumberHooks {
    private static Playwright playwright;
    private static Browser browser;
    public static Page page;
    public static APIRequestContext apiRequestContext;

    @Before
    public void setUp(Scenario scenario) {
        playwright= Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
                .setHeadless(Boolean.parseBoolean(ConfigManager.getProperty("headless", "false"))));

        Browser.NewContextOptions contextOptions = new Browser.NewContextOptions().setViewportSize(1920, 1000);

        BrowserContext context = browser.newContext(contextOptions);
        page = context.newPage();

        // API Request Context
        apiRequestContext = playwright.request().newContext(new APIRequest.NewContextOptions()
                .setBaseURL(ConfigManager.getProperty("api.base.url")));
    }

    @After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed() && page != null) {
            try{
                byte[] screenshot = page.screenshot(new Page.ScreenshotOptions().setFullPage(true));
                scenario.attach(screenshot, "image/png", "Failed_Screenshot");
            }catch (Exception e) {
                System.err.println("Screenshot Captured Failed : " + e.getMessage());
            }
        }

        // Clean Up
        if (apiRequestContext != null) {
            apiRequestContext.dispose();
        }
        if (page != null) page.close();
        if (browser != null) browser.close();
        if (playwright != null) playwright.close();
    }
}
