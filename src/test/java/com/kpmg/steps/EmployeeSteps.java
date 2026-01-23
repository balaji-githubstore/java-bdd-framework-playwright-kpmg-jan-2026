package com.kpmg.steps;

import java.util.List;
import java.util.Map;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class EmployeeSteps {

	@When("user click on PIM menu")
	public void user_click_on_pim_menu() {

	}

	@When("user click on Add Employee menu")
	public void user_click_on_add_employee_menu() {

	}

	@When("user fill the employee form")
	public void user_fill_the_employee_form(DataTable dataTable) {
		System.out.println(dataTable);

		List<Map<String, String>> list = dataTable.asMaps();
		System.out.println(list);
		System.out.println(list.get(0));
		System.out.println(list.get(0).get("firstName"));
		System.out.println(list.get(0).get("middleName"));
		System.out.println(list.get(0).get("lastName"));

	}

	@When("user click on save employee")
	public void user_click_on_save_employee() {

	}

	@Then("user should get the profile name as {string}")
	public void user_should_get_the_profile_name_as(String expectedProfileName) {
		System.out.println(expectedProfileName);
	}

	@Then("user should get the firstname field as {string}")
	public void user_should_get_the_firstname_field_as(String expectedFirstName) {
		System.out.println(expectedFirstName);
	}

}
