Feature: Shopping Cart Management

  In order to manage selected products
  As a customer
  I want to add or remove products from my shopping cart

  Background:
    Given the customer has accessed the account

  @Cart
  Scenario: Customer adds a product to the shopping cart
    When the customer adds a product to the shopping cart
    Then the shopping cart contains the selected product

  @Cart
  Scenario: Customer adds multiple products to the shopping cart
    When the customer adds multiple products to the shopping cart
    Then the shopping cart contains all selected products

  @Cart
  Scenario: Customer removes a product from the shopping cart
    Given the customer has products in the shopping cart
    When the customer removes a product from the shopping cart
    Then the shopping cart no longer contains that product

  @CartPage
  Scenario: Customer reviews selected products
    Given the customer has products in the shopping cart
    When the customer reviews the shopping cart
    Then the customer can see all selected products