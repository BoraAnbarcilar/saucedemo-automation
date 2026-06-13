Feature: Saucedemo Inventory Page Tests
  Background:
    Given user navigates to login page
    When user enters username "standard_user" as username
    And user enters password "secret_sauce" as password
    And user clicks to the "login" button


  Scenario Outline: Verify all sorting options on the inventory page
    When user selects sorting option "<sorting_option>" from the dropdown
    Then the products should be sorted correctly by "<sorting_type>"

    Examples:
      | sorting_option      | sorting_type |
      | Name (A to Z)       | Name A-Z     |
      | Name (Z to A)       | Name Z-A     |
      | Price (low to high) | Price Low    |
      | Price (high to low)| Price High   |



  Scenario: Verify adding a product to the cart and remove to the cart
    When user clicks "Add to cart" button for all products
    Then count symbol appears on the cart icon
    And  count icon text equals to added product on cart
    When user clicks "Remove" button for all products
    Then count symbol disappears on the cart icon


  Scenario Outline: Verify social link buttons are working
    When user scrolls down to the bottom of the page
    And user clicks "<social link>" button
    Then "<social link page>" should be displayed

    Examples:
      | social link | social link page                       |
      | twitter     | x.com/saucelabs                        |
      | facebook    | facebook.com/saucelabs                 |
      | linkedin    | linkedin.com/company/sauce-labs        |

  Scenario: Verify cart button is working
    When user clicks to the "cart" button
    Then user successfully navigates to "cart.html" page