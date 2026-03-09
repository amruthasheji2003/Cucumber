Feature: Add Item to the cart & Logout
  Background:
  Given The user is logged in to swag lab application

  @AddMultipleItems
  Scenario: Verify user can add multiple items to cart successfully
    When The user adds multiple items to cart:
    |Sauce Labs Backpack|
    |Sauce Labs Bike Light|
    |Sauce Labs Bolt T-Shirt|
    And user navigates to cart page
    Then The cart badge count should be "3"
    And The cart should display 3 items

  @LogOut
  Scenario:Verify user can logout successfully
    When The user clicks om the menu icon
    And The user clicks on the logout link
    Then The user should be redirected to the login page
