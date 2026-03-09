Feature: Account Access

  In order to use the shopping services
  As a registered customer
  I want to securely access my account

  Background:
    Given the customer accesses the application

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