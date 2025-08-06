
Feature: Phone Number page features

  Background: Flow till Home Page
    Given user is on Login Page
    When enter username and pwd
    And click on login
    Then landing on homepage

  @PhoneSmoke
  Scenario: Verification of PhoneNumber page
    Given user clicks on PhoneNumber menu
    Then verify PhoneNumber listing page

  @PhoneSmoke
  Scenario: Verification  PhoneNumber list which are unassigned for any of the accounts with loadMore click
    Given user clicks on PhoneNumber menu
    Then verify PhoneNumber listing page
    Then Verify Load More button
    Then Verify Refresh and Load More button is displayed


  Scenario Outline: Verification  PhoneNumber list which are assigned for an accounts with loadMore click
    Given user clicks on PhoneNumber menu
    Then verify PhoneNumber listing page
    Then User selects an account "<Account>" from global Account dropdown list
    Then User clicks on toggle button from Unassigned to Assigned
    Then Verify data in the table content or button "<Button>"

    @PhoneSmoke_Staging
    Examples:
      |Account|Button|
      |QAAccount|    |
      |NN|Buy Numbers|

    @PhoneSmoke_Beta
    Examples:
      |Account|Button|
      |BetaQAAccount|    |
      |Test|Buy Numbers|

    @PhoneSmoke_Stg3
    Examples:
      |Account|Button|
      |QAAccount|    |
      |NN|Buy Numbers|


  Scenario Outline: Verification of PhoneNumber Assignment and UnAssignment to an Account
    Given user clicks on PhoneNumber menu
    Then verify PhoneNumber listing page
    Then User selects an account "<Account>" from global Account dropdown list
    Then Verify Load More button
    Then Verify Phone number Assigned successfully "<Phonenumber>"
    Then User clicks on toggle button from Unassigned to Assigned
    Then Verify Load More button
    And verify PhNum "<Phonenumber>" should be listed in the dynamic list
    Then Verify Phone number Unassigned successfully "<Phonenumber>"
    Then User clicks on toggle button from Unassigned to Assigned
    Then Verify Load More button
    And verify PhNum "<Phonenumber>" should be listed in the dynamic list

#    @PhoneSmoke_Staging
#    Examples:
#      |Account|Phonenumber|
#      |AcForPH|+14848239847|
##      |AcForPH|+14876786768|
#
#    @PhoneSmoke_Beta
#    Examples:
#      |Account|Phonenumber|
#      |BetaTEST Auto|+14842126493|
#
#    @PhoneSmoke_Stg3
#    Examples:
#      |Account|Phonenumber|
#      |AcForPH|+14842027231|

    @DemoSmoke_Staging
    Examples:
      |Account|Phonenumber|
     |AcForPH|+14876786768|




#  Scenario Outline: Verification of Phone Number Buy and Delete
#    Given user clicks on PhoneNumber menu
#    Then verify PhoneNumber listing page
#    Then User selects an account "<Account>" from global Account dropdown list
#    And User Clicks on Buy Numbers
#    And User enters Area Code and Clicks on Search button "<AreaCode>"
#    When User click on the phone numbers "<phoneNumbersIndex>"
#    Then Phone numbers should be in both the Available and Selected Numbers tables
#    Then verify Add and Delete Phone Number
#
#  #  @PhoneSmoke
#    Examples:
#      |Account|AreaCode|phoneNumbersIndex|
#      |QAAccount|484|1|

  Scenario Outline: Verification of selected phone numbers from available list are visible in selected list By check the checkbox
    Given user clicks on PhoneNumber menu
#   Then verify PhoneNumber listing page
    Then User selects an account "<Account>" from global Account dropdown list
    And User Clicks on Buy Numbers
    And User enters Area Code and Clicks on Search button "<AreaCode>"
    When User click on the phone numbers "<phoneNumbersIndex>"
    Then Phone numbers should be in both the Available and Selected Numbers tables

    @PhoneSmoke_Staging
    Examples:
      |Account|AreaCode|phoneNumbersIndex|
      |QAAccount|484|1,2|
#      |Account for PhoneNumber|484|10,20|

    @PhoneSmoke_Beta
    Examples:
      |Account|AreaCode|phoneNumbersIndex|
      |BetaQAAccount|484|1,2|

    @PhoneSmoke_Stg3
    Examples:
      |Account|AreaCode|phoneNumbersIndex|
      |QAAccount|484|1,2|


  Scenario Outline: Verification of selected phone numbers from available list are visible in selected list By using Drag and Drop
    Given user clicks on PhoneNumber menu
#    Then verify PhoneNumber listing page
    Then User selects an account "<Account>" from global Account dropdown list
    And User Clicks on Buy Numbers
    And User enters Area Code and Clicks on Search button "<AreaCode>"
    When User drag and drop the phone numbers "<phoneNumbers>" to the Selected Numbers table
    Then Phone numbers should be only in the Selected Numbers table

    @PhoneSmoke_Staging
    Examples:
      |Account|AreaCode|phoneNumbers|
      |QAAccount|484|1,2|
      |QAAccount|484|3,4|


    @PhoneSmoke_Beta
    Examples:
      |Account|AreaCode|phoneNumbers|
      |BetaQAAccount|484|1,2|
      |BetaQAAccount|484|3,4|

    @PhoneSmoke_Stg3
    Examples:
      |Account|AreaCode|phoneNumbers|
      |QAAccount|484|1,2|
      |QAAccount|484|3,4|

  Scenario Outline: Verification of user uncheck Phone Number in Available Numbers and verify Phone Number is removed from Selected Numbers
    Given user clicks on PhoneNumber menu
    Then User selects an account "<Account>" from global Account dropdown list
#    Then verify PhoneNumber listing page
    And User Clicks on Buy Numbers
    And User enters Area Code and Clicks on Search button "<AreaCode>"
    When User click on the phone numbers "<phoneNumbersIndex>"
    Then Phone numbers should be in both the Available and Selected Numbers tables
    Then user uncheck Phone Number in Available Numbers and verify Phone Number is removed from Selected Numbers

    @PhoneSmoke_Staging
    Examples:
      |Account|AreaCode|phoneNumbersIndex|
      |QAAccount|484|1,2|
      |QAAccount|484|5,6|

    @PhoneSmoke_Beta
    Examples:
      |Account|AreaCode|phoneNumbersIndex|
      |BetaQAAccount|484|1,2|
      |BetaQAAccount|484|3,4|

    @PhoneSmoke_Stg3
    Examples:
      |Account|AreaCode|phoneNumbersIndex|
      |QAAccount|484|1,2|
      |QAAccount|484|5,6|

  Scenario Outline: Verification of user Erase Phone Number in selected Numbers and verify Phone Number is removed from Selected Numbers
    Given user clicks on PhoneNumber menu
    Then User selects an account "<Account>" from global Account dropdown list
#    Then verify PhoneNumber listing page
    And User Clicks on Buy Numbers
    And User enters Area Code and Clicks on Search button "<AreaCode>"
    When User click on the phone numbers "<phoneNumbersIndex>"
    Then Phone numbers should be in both the Available and Selected Numbers tables
    Then user Erase Phone Number in selected Numbers and verify Phone Number is removed from Selected Numbers

    @PhoneSmoke_Staging
    Examples:
      |Account|AreaCode|phoneNumbersIndex|
      |QAAccount|484|1,2|
      |QAAccount|484|3,4|

    @PhoneSmoke_Beta
    Examples:
      |Account|AreaCode|phoneNumbersIndex|
      |BetaQAAccount|484|1,2|
      |BetaQAAccount|484|3,4|

    @PhoneSmoke_Stg3
    Examples:
      |Account|AreaCode|phoneNumbersIndex|
      |QAAccount|484|1,2|
      |QAAccount|484|3,4|

  Scenario Outline: Verification of check the CheckAll checkbox to get all the available numbers visible in selected list.
    Given user clicks on PhoneNumber menu
#    Then verify PhoneNumber listing page
    Then User selects an account "<Account>" from global Account dropdown list
    And User Clicks on Buy Numbers
    And User enters Area Code and Clicks on Search button "<AreaCode>"
    And click on select all check box to select all the numbers
    Then Phone numbers should be in both the Available and Selected Numbers tables

    @PhoneSmoke_Staging
    Examples:
      |Account|AreaCode|
      |QAAccount|484|

    @PhoneSmoke_Beta
    Examples:
      |Account|AreaCode|
      |BetaQAAccount|484|

    @PhoneSmoke_Stg3
    Examples:
      |Account|AreaCode|
      |QAAccount|484|

  Scenario Outline: Verification of Uncheck the CheckAll checkbox to get all the available numbers Vanished in selected list.
    Given user clicks on PhoneNumber menu
#    Then verify PhoneNumber listing page
    Then User selects an account "<Account>" from global Account dropdown list
    And User Clicks on Buy Numbers
    And User enters Area Code and Clicks on Search button "<AreaCode>"
    And click on select all check box to select all the numbers
    Then Phone numbers should be in both the Available and Selected Numbers tables
    And click on select all check box to select all the numbers
    Then user uncheck Phone Number in Available Numbers and verify Phone Number is removed from Selected Numbers

    @PhoneSmoke_Staging
    Examples:
      |Account|AreaCode|
      |QAAccount|484|

    @PhoneSmoke_Beta
    Examples:
      |Account|AreaCode|
      |BetaQAAccount|484|

    @PhoneSmoke_Stg3
    Examples:
      |Account|AreaCode|
      |QAAccount|484|