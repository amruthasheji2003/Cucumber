Feature: Product Exploration

  In order to select products for purchase
  As a customer
  I want to explore available products

  Background:
    Given the customer has accessed the account

  @Product
  Scenario: Customer views available products
    Then the customer can view the available products

  @Product
  Scenario: Customer views product details
    Then the customer can see product information including name, description, and price

  @Product
  Scenario: Customer organizes products alphabetically
    When the customer organizes products alphabetically
    Then the products are displayed in alphabetical order

  @Product
  Scenario: Customer organizes products by price
    When the customer organizes products by price
    Then the products are displayed based on price order