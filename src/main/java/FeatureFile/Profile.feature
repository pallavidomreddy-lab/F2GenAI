Feature: Check ProfileScreen
  I want to use this template for my feature file

  Background: Flow till Home Page
    Given user is on Login Page
    When enter username and pwd
    And click on login
    Then landing on homepage


  @Profile
  Scenario: Verification of Profile page landing
    Given user clicks on Profile image and navigate to Profile screen



  @Profile
  Scenario: Verification of Profile Settings page Sections after landing
    Given user clicks on Profile image and navigate to Profile screen
    Then Verify the Sections on Profile Settings page


  Scenario Outline: Verification of update Information on Profile Settings page and replace with old inputs
    Given user clicks on Profile image and navigate to Profile screen
#    When User Click on Edit Details "<originalFName>","<originalLName>"
    When User Updates "<UpdateFName>" or "<updateLName>"
#    When User Click on Edit Details "<UpdateFName>","<updateLName>"
    When User Updates "<originalFName>" or "<originalLName>"

    @Profile_Staging
    Examples:
      |originalFName|originalLName|UpdateFName|updateLName|
      |pallavi|domreddy|pallavii|domreddyy|

    @Profile_Beta
    Examples:
      |originalFName|originalLName|UpdateFName|updateLName|
      |pallavi|domreddy|pallavii|domreddyy|

    @Profile_Stg3
    Examples:
      |originalFName|originalLName|UpdateFName|updateLName|
      |pallavi|domreddy|pallavii|domreddyy|

#  Scenario Outline: Verification of update Password on Profile Settings page and replace Update with Old Password
#    Given user clicks on Profile image and navigate to Profile screen
#    When User Updates "<Set1Oldpassword>" or "<Set1Newpassowrd>" or "<Set1Confirmpassowrd>"
#    When User Updates "<Set2Oldpassword>" or "<Set2Newpassowrd>" or "<Set2Confirmpassowrd>"
#
#    @Profile_Staging
#    Examples:
#      |Set1Oldpassword|Set1Newpassowrd|Set1Confirmpassowrd|Set2Oldpassword|Set2Newpassowrd|Set2Confirmpassowrd|
#      |Pallavi@1111|Pallavi@11111|Pallavi@11111|Pallavi@11111|Pallavi@1111|Pallavi@1111|
#
#    @Profile_Beta
#    Examples:
#      |Set1Oldpassword|Set1Newpassowrd|Set1Confirmpassowrd|Set2Oldpassword|Set2Newpassowrd|Set2Confirmpassowrd|
#      |Pallavi@1111|Pallavi@11111|Pallavi@11111|Pallavi@11111|Pallavi@1111|Pallavi@1111|


  Scenario Outline: Verification of error message when new password is same as old password on Profile Settings page
    Given user clicks on Profile image and navigate to Profile screen
    When User enters "<Oldpassword>" or "<Newpassowrd>" or "<Confirmpassowrd>"
    Then Verify error message on new password is same as old password

    @Profile_Staging
    Examples:
      |Oldpassword|Newpassowrd|Confirmpassowrd|
      |Pallavi@1111|Pallavi@1111|Pallavi@1111|

    @Profile_Beta
    Examples:
      |Oldpassword|Newpassowrd|Confirmpassowrd|
      |Pallavi@1111|Pallavi@1111|Pallavi@1111|

    @Profile_Stg3
    Examples:
      |Oldpassword|Newpassowrd|Confirmpassowrd|
      |Pallavi@1111|Pallavi@1111|Pallavi@1111|


  Scenario Outline: Verification of error message when new password and confirm password are not same on Profile Settings page
    Given user clicks on Profile image and navigate to Profile screen
    When User enters "<Oldpassword>" or "<Newpassowrd>" or "<Confirmpassowrd>"
    Then Verify error message on new password and confirm password are different

    @Profile_Staging
    Examples:
      |Oldpassword|Newpassowrd|Confirmpassowrd|
      |Pallavi@1111|Pallavi@12345|Pallavi@45321|

    @Profile_Beta
    Examples:
      |Oldpassword|Newpassowrd|Confirmpassowrd|
      |Pallavi@1111|Pallavi@12345|Pallavi@45321|

    @Profile_Stg3
    Examples:
      |Oldpassword|Newpassowrd|Confirmpassowrd|
      |Pallavi@1111|Pallavi@12345|Pallavi@45321|


  Scenario Outline: Verification of error message when new password is not 12char long on Profile Settings page
    Given user clicks on Profile image and navigate to Profile screen
    When User enters "<Oldpassword>" or "<Newpassowrd>" or "<Confirmpassowrd>"
    Then Verify error message on new password is not 12char long

    @Profile_Staging
    Examples:
      |Oldpassword|Newpassowrd|Confirmpassowrd|
      |Pallavi@1111|Pallavi@123|Pallavi@123|

    @Profile_Beta
    Examples:
      |Oldpassword|Newpassowrd|Confirmpassowrd|
      |Pallavi@1111|Pallavi@123|Pallavi@123|

    @Profile_Stg3
    Examples:
      |Oldpassword|Newpassowrd|Confirmpassowrd|
      |Pallavi@1111|Pallavi@123|Pallavi@123|

  Scenario Outline: Verification of error message when new password is not Strong with Specified business rule Profile Settings page
    Given user clicks on Profile image and navigate to Profile screen
    When User enters "<Oldpassword>" or "<Newpassowrd>" or "<Confirmpassowrd>"
    Then Verify error message on new password is not Strong with Specified business rule

    @Profile_Staging
    Examples:
      |Oldpassword|Newpassowrd|Confirmpassowrd|
      |Pallavi@1111|PallaviPallavi|PallaviPallavi|

    @Profile_Beta
    Examples:
      |Oldpassword|Newpassowrd|Confirmpassowrd|
      |Pallavi@1111|PallaviPallavi|PallaviPallavi|

    @Profile_Stg3
    Examples:
      |Oldpassword|Newpassowrd|Confirmpassowrd|
      |Pallavi@1111|PallaviPallavi|PallaviPallavi|

  Scenario Outline: Verification of error message when old password given incorrect while update on Profile Settings page
    Given user clicks on Profile image and navigate to Profile screen
    When User enters "<Oldpassword>" or "<Newpassowrd>" or "<Confirmpassowrd>"
    Then Verify error message on old password is incorrect on update

    @Profile_Staging
    Examples:
      |Oldpassword|Newpassowrd|Confirmpassowrd|
      |Pallavi@12345|Pallavi@1234|Pallavi@1234|

    @Profile_Beta
    Examples:
      |Oldpassword|Newpassowrd|Confirmpassowrd|
      |Pallavi@12345|Pallavi@1234|Pallavi@1234|

    @Profile_Stg3
    Examples:
      |Oldpassword|Newpassowrd|Confirmpassowrd|
      |Pallavi@12345|Pallavi@1234|Pallavi@1234|
 
  @Profile
  Scenario: Verification of the text strike out after user enters strong password with specified combination on Profile Settings page
    Given user clicks on Profile image and navigate to Profile screen
    Then Verify the text strike out after user enters strong password with specified combination