Feature: Adding Item to Cart
  Scenario: Adding Bag to Cart
  Given I am present on Swag lab Login Page
    When I have done login
    And I have added bag to Cart
    Then the bag should be present in cart

  Scenario:Adding Tshirt to Cart
    Given I am present on Swag lab Login Page
    When I have done login
    And I have added Tshirt to Cart
    Then the Tshirt should be present in cart

