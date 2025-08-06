
Feature:VOIP User Portal page features

  Background: Flow till Home Page
    Given user is on Login Page
    When enter username and pwd
    And click on login
    Then landing on homepage


  Scenario Outline: Verification of Media Portal page with Listing
    Given user clicks on Media Portal menu
    Then User selects an account "<Account>" from global Account dropdown list
    Then verify Media Portal listing page

    @MediaSmoke_Staging
    Examples:
      |Account|
      |QAAccount|

    @MediaSmoke_Beta
    Examples:
      |Account|
      |BetaQAAccount|

    @MediaSmoke_Stg3
    Examples:
      |Account|
      |QAAccount|

  Scenario Outline: Verification Add Media Add and Delete Media
    Given user clicks on Media Portal menu
    Then verify Media Portal listing page
    Then User selects an account "<Account>" from global Account dropdown list
    Then User Clicks Create Media button
    And user enter all the details for Media "<Account>","<MediaName>","<FileName>"
    And User click on the Add Media button
    Then Verify Media saved successfully
    And verify AccRecord "<MediaName>" should be listed in the dynamic list
    Then Verify Media Deleted successfully "<MediaName>"

    @MediaSmoke_Staging
    Examples:
      |Account|MediaName|FileName|
      |QAAccount|AutomationMedia|OOG_1MB.ogg|

    @MediaSmoke_Beta
    Examples:
      |Account|MediaName|FileName|
      |BetaQAAccount|BTAutomationMedia|OOG_1MB.ogg|

    @MediaSmoke_Stg3
    Examples:
      |Account|MediaName|FileName|
      |QAAccount|StgTrATMedia|OOG_1MB.ogg|


  Scenario Outline: Verification of View Media
    Given user clicks on Media Portal menu
    Then verify Media Portal listing page
    Then User selects an account "<Account>" from global Account dropdown list
    Then User clicks on View Details "<Account>","<MediaName>","<FileName>"
    Then verify Media Details "<Account>","<MediaName>","<FileName>"

    @MediaSmoke_Staging
    Examples:
      |Account|MediaName|FileName|
      |QAAccount|AutomationMediaView|OOG_1MB.ogg|
    @MediaSmoke_Beta
    Examples:
      |Account|MediaName|FileName|
      |BetaQAAccount|AutomationMediaView|MP3_1MB.mp3|
    @MediaSmoke_Stg3
    Examples:
      |Account|MediaName|FileName|
      |QAAccount|STGTrATMediaView|OOG_1MB.ogg|

  Scenario Outline: Verify sorting in Media listing for the column <column>  <order>
    Given user clicks on Media Portal menu
    Then verify Media Portal listing page
    Then User selects an account "<Account>" from global Account dropdown list
    Then the column should be sorted by "<column>"

    @MediaSmoke_Staging
    Examples:
      |Account |column|
      |QAAccount |Name|

    @MediaSmoke_Beta
    Examples:
      |Account |column|
      |BetaQAAccount|Name|

    @MediaSmoke_Stg3
    Examples:
      |Account |column|
      |QAAccount |Name|