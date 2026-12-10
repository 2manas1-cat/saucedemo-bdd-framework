Feature: Customer login

  @smoke
  Scenario Outline: Customer signs in with a valid account
    Given the customer is on the SauceDemo login page
    When the customer signs in with "<username>" and "<password>"
    Then the customer is redirected to the product page

    Examples:
    |username|password|
    |standard_user|secret_sauce|

  
  Scenario Outline: Customer signs in with an invalid password
    Given the customer is on the SauceDemo login page
    When the customer signs in with "<username>" and "<password>"
    Then alert message is displayed on the login page and user is not redirected to product page

    Examples:
    |username|password|
    |standard_user|secret_sa|

Scenario Outline: Customer signs in with an invalid username
    Given the customer is on the SauceDemo login page
    When the customer signs in with "<username>" and "<password>"
    Then alert message is displayed on the login page and user is not redirected to product page

    Examples:
    |username|password|
    |standard_u|secret_sauce|



