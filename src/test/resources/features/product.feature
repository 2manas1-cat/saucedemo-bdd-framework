Feature: Product catalogue

  Background:
    Given the customer is logged in and on the products page

  Scenario: Product cards show the required information
    Then every product card shows a name, description, price,image and has add to cart

  @productDetails
  Scenario Outline: Product details match the catalogue when opened by name or image
    When the customer opens details for "<product>" using the "<link>" link
    Then the product details show the same name and price as the catalogue

    Examples:
      | product               | link  |
      | Sauce Labs Backpack   | name  |
      | Sauce Labs Backpack   | image |
      | Sauce Labs Bike Light | name  |
      | Sauce Labs Bike Light | image |
  @manas
  Scenario Outline: A product can be added to the cart
    When the customer adds <"product"> to the cart
    And the customer opens the cart
    Then <"product"> is displayed in the cart

    Examples:
      | "product"             |
      | "Sauce Labs Backpack" |

  Scenario Outline: The cart badge counts added products
    When the customer adds <"product"> to the cart
    And the customer adds <"product2"> to the cart
    Then the cart badge shows 2 items

    Examples:
      | "product"             | "product2"             |
      | "Sauce Labs Backpack" | "Sauce Labs Bike Light" |

  Scenario Outline: The cart badge disappears when the last product is removed
    When the customer adds <"product"> to the cart
    And the customer removes <"product"> from the cart
    Then the cart badge is not displayed

    Examples:
      | "product"             |
      | "Sauce Labs Backpack" |

  Scenario: Products can be sorted by price from low to high
    When the customer sorts products by price from low to high
    Then product prices are displayed in ascending order

   @sortDescending
  Scenario: Products can be sorted by price from high to low
    When the customer sorts products by price from high to low
    Then product prices are displayed in descending order

  @sortNamesAZ
  Scenario: Products can be sorted by name from A to Z
    When the customer sorts products by name from Z to A
    And the customer sorts products by name from A to Z
    Then product names are displayed in ascending order

  @sortNames
  Scenario: Products can be sorted by name from Z to A
    When the customer sorts products by name from Z to A
    Then product names are displayed in descending order

