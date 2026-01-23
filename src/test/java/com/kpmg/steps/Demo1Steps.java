package com.kpmg.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Demo1Steps {

	@Given("user have browser with application")
	public void user_have_browser_with_application() {
		System.out.println("given");
	}

	@When("user enter username as {string}")
	public void user_enter_username_as(String username) {
		System.out.println("when" + username);
	}

	@When("user enter password as {string}")
	public void user_enter_password_as(String password) {
		System.out.println("when" + password);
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
