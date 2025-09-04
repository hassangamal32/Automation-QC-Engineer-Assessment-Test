@orangehrm
Feature: Admin user CRUD on OrangeHRM

  Scenario: Add user then delete user and validate records count changes
    Given I open the OrangeHRM portal "<URL>"
    When I login as username "<Username>" and password "<Password>"
    And I go to the Admin Users page
    Then I capture the current number of records
    When I add a new user with existing employee "<EmployeeName>"
    Then the number of records should increase by 1
    When I search for the newly created username
    Then I should see the user in the results
    When I delete the newly created user
    Then the number of records should decrease by 1
    Examples:
      | EmployeeName       |Username  |Password  |URL|
    |a              |Admin     |admin123  |https://opensource-demo.orangehrmlive.com/ |
