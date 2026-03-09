Feature: AddtoCart FUnctionality
  Scenario: Adding products to cart
    Given The user is in "https://www.saucedemo.com/"
    When The user enter "standard_user"
    And user enter "secret_sauce"
    And click on login button
    And add "Sauce Labs Backpack" and "Sauce Labs Bike Light" to cart
    And click on cart icon
    Then Items should be added to cart
