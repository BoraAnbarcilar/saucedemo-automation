
Feature:  Saucedemo Cart Page Tests (E2E)
  Background:
    Given user navigates to login page
    When user enters username "standard_user" as username
    And user enters password "secret_sauce" as password
    And user clicks to the "login" button
    When user selects sorting option "Price (low to high)" from the dropdown
    And user clicks Add to cart button for product
    When user clicks to the "cart" button


     Scenario: Remove function on cart
      When user clicks to the remove button
      Then product should be removed

     Scenario: Checkout product function on cart
       When user clicks to the "checkout" button
       Then user successfully navigates to "checkout-step-one.html" page
       And user enters "Billy","Butcher"and "100" as firstname,lastname and zip code
       And user clicks to the "continue" button
       Then user successfully navigates to "checkout-step-two.html" page
       And user clicks to the "finish" button
       Then complete header must be displayed

