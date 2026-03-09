Feature: LoginFunctionality
  Scenario: login using valid credentials
    Given The user is present on swaglablogin page
    When The user enters valid username
    And The user enters valid password
    And The user clicks login button
    Then The home page should be displayed

  Scenario: login using invalid credentials
    Given The user is present on swaglablogin page
    When The user enters invalid username
    And The user enters invalid password
    And The user clicks login button
    Then The home page should be displayed