Feature: Fetching Data from Excel
  Scenario Outline: Reading Excel data using DataTable
    Given The user is present on "https://www.saucedemo.com/"
    When The user enters the data from excel "<row>"
    And The user clicks on the login button
    Then home page will be displayed

    Examples:
    |row|
    |1  |
    |2  |
    |3  |
    |4  |
    |5 |