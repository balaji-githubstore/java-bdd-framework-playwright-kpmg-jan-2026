package com.kpmg.base;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class AutomationHooks {

	private Playwright playwright;
	public Page page;

	/**
	 * Runs before each Scenario
	 */
	@Before
	public void beforeScenario() {
		playwright = Playwright.create();
		Browser browser = playwright.chromium().launch(new LaunchOptions().setHeadless(false).setChannel("chrome"));
		BrowserContext context = browser.newContext();
		page = context.newPage();
		page.navigate("https://opensource-demo.orangehrmlive.com");
	}

	/**
	 * Runs after each Scenario
	 */
	@After
	public void endScenario() {
		playwright.close();
	}
}
