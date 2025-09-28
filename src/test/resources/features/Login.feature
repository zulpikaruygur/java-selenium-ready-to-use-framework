Feature: Login Functionality

  Scenario: Successful Login
    Given I am on the login page
    When I enter username 'testuser' and password 'testpassword'
    Then I should be logged in successfully
