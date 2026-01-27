package com.kpmg.steps;

import com.kpmg.base.AutomationHooks;
import com.microsoft.playwright.Page.WaitForNavigationOptions;
import com.microsoft.playwright.options.WaitUntilState;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps {
	
	private AutomationHooks hooks;
	public LoginSteps(AutomationHooks hooks)
	{
		this.hooks=hooks;
	}

	@Given("user have browser with application")
	public void user_have_browser_with_application() {

	}

	@When("user enter username as {string}")
	public void user_enter_username_as(String username) {
		this.hooks.page.locator("xpath=//input[@name='username']").fill(username);
	}

	@When("user enter password as {string}")
	public void user_enter_password_as(String password) {
		hooks.page.locator("xpath=//input[@name='password']").fill(password);
	}

	@When("user click on login")
	public void user_click_on_login() {
		System.out.println("when login");
	}

	@Then("user should get access to dashboard with header {string}")
	public void user_should_get_access_to_dashboard_with_header(String expectedHeader) {
		System.out.println("then" + expectedHeader);
	}

	@Then("user should not get access to portal with error as {string}")
	public void user_should_not_get_access_to_portal_with_error_as(String expectedError) {
		System.out.println("then" + expectedError);
	}

}
