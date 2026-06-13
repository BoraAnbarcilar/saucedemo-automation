
Feature: Saucedemo Login Tests

  Background:
   Given user navigates to login page

  Scenario: Login Function Happy Test
   When user enters username "standard_user" as username
    And user enters password "secret_sauce" as password
    And user clicks to the "login" button
    Then user successfully navigates to "inventory.html" page

  Scenario Outline: Login Function Negative Test
    When user enters username "<username>" as username
    And user enters password "<password>" as password
    And user clicks to the "login" button
    Then user logs in unsuccessfully and receives an error "<message>"
    Examples:
      | username       | password   | message |
      | locked_out_user|secret_sauce|Sorry, this user has been locked out.|
      |wrong_user    |secret_sauce|Username and password do not match any user in this service|
