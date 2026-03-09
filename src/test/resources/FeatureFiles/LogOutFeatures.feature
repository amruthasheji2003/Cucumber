Feature: Account Exit

  In order to secure my account
  As a customer
  I want to exit the account safely

  Background:
    Given the customer has accessed the account

  @Logout
  Scenario: Customer exits the account
    When the customer exits the account
    Then the customer no longer has access to the account

  @Security
  Scenario: Customer cannot access account features after exiting
    Given the customer has exited the account
    When the customer attempts to access account features
    Then access is not allowed