Feature: Registration
  Scenario: Register with valid data
    Given the user is present on "https://demoqa.com/automation-practice-form"
    When the user enters following data
    |fName |John              |
    |lName |Doe               |
    |email |demo2003@gmail.com|
    |gender|female            |
    |mobile|9988776655        |
    |dob   |27 Jan 2003       |
    |sub   |Cucumber          |
    |hobby |Reading           |
    Then the Registration should be successfull
