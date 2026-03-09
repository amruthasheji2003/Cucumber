Feature: Login using placeholder
  Scenario: LOgin for performance glitch user
    Given The user is present on swaglablogin website
    When The user enters the credentials
      | username                | password   |
      | performance_glitch_user |secret_sauce|
    And The user perform login functionality
    Then The home page should  displayed


