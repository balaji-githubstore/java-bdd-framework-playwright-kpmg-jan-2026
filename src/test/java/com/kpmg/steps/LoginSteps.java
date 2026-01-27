package com.kpmg.steps;

import org.testng.Assert;

import com.kpmg.pages.DashboardPage;
import com.kpmg.pages.LoginPage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps {

	private LoginPage login;
	private DashboardPage dashboard;

	public LoginSteps(LoginPage login, DashboardPage dashboard) {
		this.login = login;
		this.dashboard = dashboard;
	}

	@Given("user have browser with application")
	public void user_have_browser_with_application() {
		login.waitForApplicationNetworkIdle();
	}

	@When("user enter username as {string}")
	public void user_enter_username_as(String username) {
		login.enterUsername(username);
	}

	@When("user enter password as {string}")
	public void user_enter_password_as(String password) {
		login.enterPassword(password);
	}

	@When("user click on login")
	public void user_click_on_login() {
		login.clickOnLogin();
	}

	@Then("user should get access to dashboard with header {string}")
	public void user_should_get_access_to_dashboard_with_header(String expectedHeader) {
		Assert.assertEquals(dashboard.getDashboardHeader(), expectedHeader);
	}

	@Then("user should not get access to portal with error as {string}")
	public void user_should_not_get_access_to_portal_with_error_as(String expectedError) {
		Assert.assertEquals(login.getInvalidErrorMessage(), expectedError);
	}

}
