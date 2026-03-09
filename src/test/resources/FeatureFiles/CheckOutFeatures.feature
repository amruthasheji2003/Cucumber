Feature: Purchase Completion

  In order to complete a purchase
  As a customer
  I want to provide required purchase details and confirm the order

  Background:
    Given the customer has products in the shopping cart

  @Checkout
  Scenario: Customer provides purchase information
    When the customer provides purchase information
    Then the customer can continue with the purchase

  @Checkout
  Scenario: Customer completes the purchase successfully
    Given the customer has provided purchase information
    When the customer confirms the purchase
    Then the customer receives purchase confirmation

  @Checkout
  Scenario: Customer sees total purchase amount
    When the customer reviews the order summary
    Then the customer can see the total purchase amount

  @Negative
  Scenario: Customer cannot complete purchase without products
    Given the shopping cart is empty
    When the customer attempts to complete the purchase
    Then the customer cannot continue the purchase