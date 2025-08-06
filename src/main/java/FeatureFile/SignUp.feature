Feature: Check ProfileScreen
  I want to use this template for my feature file

  Background: Flow till Home Page
    Given user is on Login Page
    When enter username and pwd
    And click on login
    Then landing on homepage

  Scenario Outline: User Signup Process
    Given user is on the Signup Page
    When user enters "<FirstName>", "<LastName>", "<EmailID>", "<BusinessNumber>", "<MobileNumber>", "<CompanyName>", "<Password>", "<ConfirmPassword>"
    And user selects "<BusinessCode>", "<MobileCode>", "<Country>"
    And user clicks on the "Send OTP" button
    Then verify the OTP is sent successfully

    Examples:
      | FirstName | LastName | EmailID          | BusinessCode | BusinessNumber | MobileCode | MobileNumber | CompanyName | Country  | Password    | ConfirmPassword |
      | John      | Doe      | john.doe@test.com | +44         | 1234567890     | +44        | 9876543210   | TestCorp    | UK       | Test@12345  | Test@12345      |
