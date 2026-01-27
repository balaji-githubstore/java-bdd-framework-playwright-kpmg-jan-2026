package com.kpmg.pages;

import com.kpmg.base.AutomationHooks;
import com.kpmg.base.PlaywrightKeywords;
import com.microsoft.playwright.Page;

public class DashboardPage  extends PlaywrightKeywords {
	
	private Page page;

	public DashboardPage(AutomationHooks hooks) {
		super(hooks.page);
		this.page = hooks.page;
	}

	public String getDashboardHeader()
	{
		return page.locator("xpath=//h6[contains(normalize-space(),'Dashb')]").innerText();
	}
}
