@employee @regression
Feature: Employee
In order to manage the employee records
as a user
I want to add, edit, delete employee details 

	@ignore  @smoke
  Scenario Outline: AddValidEmployee
    Given user have browser with application
    When user enter username as "<username>"
    And user enter password as "<password>"
    And user click on login
    And user click on PIM menu
    And user click on Add Employee menu
    And user fill the employee form
      | firstName    | middleName    | lastName    |
      | <first_name> | <middle_name> | <last_name> |
    And user click on save employee
    Then user should get the profile name as "<first_name> <last_name>"
    And user should get the firstname field as "<first_name>"

    Examples:
      | username | password | first_name | middle_name | last_name |
      | Admin    | admin123 | peter      | w           | wing      |
      | Admin    | admin123 | john       | w           | wick      |
