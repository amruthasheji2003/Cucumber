Feature: Data fetching from Excel
  Scenario Outline: Fetching data from excel dynamically
    Given The user is currently on swag login page
    When The user gives "<username>" and "<password>"
    And The user hits login button
    Then The home page should be visible

    Examples:
    |username|password|
    #|demo|pass|
