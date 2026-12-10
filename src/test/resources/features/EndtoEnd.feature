Feature: Customer checkout

  Background:
    Given the customer is logged in and on the products page

  @checkout
  Scenario Outline: Customer successfully purchases a product
    When the customer adds "<product>" to the cart
    And the customer opens the cart
    Then "<product>" is displayed in the cart

    When the customer proceeds to checkout
    Then the checkout information page is displayed

    When the customer enters "<firstname>", "<lastname>" and "<postalcode>"
    And the customer continues to the order overview
    Then the order overview page is displayed
    And the selected product has the correct "<product>" and "<quantity>"

    When the customer finishes the order
    Then the checkout complete page is displayed
    And an order confirmation message is displayed

    Examples:
      | product             | firstname | lastname | postalcode | quantity |
      | Sauce Labs Backpack | Test      | Customer | 12345      | 1       |
