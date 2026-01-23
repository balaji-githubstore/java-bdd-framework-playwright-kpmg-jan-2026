Feature: Login
In order to manage employee details 
as a user
I would like to access the employee dashboard

  Scenario: ValidLogin
    Given user have browser with application
    When user enter username as "Admin"
    And user enter password as "admin123"
    And user click on login
    Then user should get access to dashboard with header "dashboard"

  Scenario Outline: InvalidLogin
    Given user have browser with application
    When user enter username as "<username>"
    And user enter password as "<password>"
    And user click on login
    Then user should not get access to portal with error as "<expected_error>"

    Examples:
      | username | password | expected_error      |
      | john     | john123  | Invalid credentials |
      | kim      | kim123   | Invalid credentials |
