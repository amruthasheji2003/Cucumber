Feature: Customer purchases products from SauceDemo application
  In order to buy products online
  As a customer
  I want to access my account, manage products, and complete purchases successfully


  Background:
    Given the customer accesses the SauceDemo application


  @Login @Positive
  Scenario: Customer accesses account with valid information
    When the customer provides valid account information
    Then the customer gains access to the product catalog


  @Login @Negative
  Scenario: Customer cannot access account with invalid username
    When the customer provides an invalid username
    Then the customer is informed that access is not allowed


  @Login @Negative
  Scenario: Customer cannot access account with invalid password
    When the customer provides an invalid password
    Then the customer is informed that access is not allowed


  @Login @Negative
  Scenario: Customer cannot access account without providing information
    When the customer attempts to access the account without providing required information
    Then the customer is informed that information is required


  @Login @Negative
  Scenario: Locked customer cannot access account
    When the locked customer attempts to access the account
    Then the customer is informed that the account is locked


  @Product
  Scenario: Customer views available products
    Given the customer has accessed the account
    Then the customer can view the available products


  @Product
  Scenario: Customer views product details
    Given the customer has accessed the account
    Then the customer can see product information including name, description, and price


  @Product
  Scenario: Customer organizes products alphabetically
    Given the customer has accessed the account
    When the customer organizes products alphabetically
    Then the products are displayed in alphabetical order


  @Product
  Scenario: Customer organizes products by price
    Given the customer has accessed the account
    When the customer organizes products by price
    Then the products are displayed based on price order


  @Cart
  Scenario: Customer adds a product to the shopping cart
    Given the customer has accessed the account
    When the customer adds a product to the shopping cart
    Then the shopping cart contains the selected product


  @Cart
  Scenario: Customer adds multiple products to the shopping cart
    Given the customer has accessed the account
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


  @Checkout
  Scenario: Customer provides purchase information
    Given the customer has products in the shopping cart
    When the customer provides purchase information
    Then the customer can continue with the purchase


  @Checkout
  Scenario: Customer completes the purchase
    Given the customer has provided purchase information
    When the customer confirms the purchase
    Then the customer receives purchase confirmation


  @Checkout
  Scenario: Customer sees total purchase amount
    Given the customer is completing the purchase
    Then the customer can see the total purchase amount


  @Negative
  Scenario: Customer cannot complete purchase without products
    Given the shopping cart is empty
    When the customer attempts to complete the purchase
    Then the customer cannot continue the purchase


  @Logout
  Scenario: Customer exits the account
    Given the customer has accessed the account
    When the customer exits the account
    Then the customer no longer has access to the account


  @Security
  Scenario: Customer cannot access account features after exiting
    Given the customer has exited the account
    When the customer attempts to access account features
    Then access is not allowed


  @UI
  Scenario: Customer sees application identity
    When the customer accesses the application
    Then the customer can see the application identity


  @Performance
  Scenario: Customer accesses products after account access
    Given the customer provides valid account information
    Then the customer can access products without delay