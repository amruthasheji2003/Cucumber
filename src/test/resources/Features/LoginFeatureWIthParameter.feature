Feature: Login Functionality uaing Parameter
  Scenario: Valid Login
    Given The user is on "https://www.saucedemo.com/"
    When The user enters "standard_user" and enters "secret_sauce"
    And clicks on login button
    Then home page is dispalyed