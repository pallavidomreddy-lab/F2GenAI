#@Device
#  we can enter  @DeviceSmoke above and place the same in runner class if we want to execute whole feature class.
Feature:Device Portal page features

  Background: Flow till Home Page
    Given user is on Login Page
    When enter username and pwd
    And click on login
    Then landing on homepage

  @DeviceSmoke
  Scenario: Verification of Device Portal page
    Given user clicks on Device Portal menu
    Then verify Device Portal listing page

  @DeviceSmoke
  Scenario Outline: Verification of Add and delete Device
    Given user clicks on Device Portal menu
    Then verify Device Portal listing page
    Then User selects an account "<Account>" from global Account dropdown list
    When User clicks on create Device Button
    Then User enters all the details on General Tab and SIP Tab and Caller ID Tab then Add and Delete Device

    @DeviceSmoke_Staging
    Examples:
      |Account|
      |QAAccount|

    @DeviceSmoke_Beta
    Examples:
      |Account|
      |BetaQAAccount|

    @DeviceSmoke_Stg3
    Examples:
      |Account|
      |QAAccount|

  Scenario Outline: Verification of Edit Device, after the update done replace with old inputs
    Given user clicks on Device Portal menu
    Then verify Device Portal listing page
    Then User selects an account "<Account>" from global Account dropdown list
    When User Click on Edit and update Details and replace with old inputs


    @DeviceSmoke_Staging
    Examples:
      |Account|
      |QAAccount|

    @DeviceSmoke_Beta
    Examples:
      |Account|
      |BetaQAAccount|

    @DeviceSmoke_Stg3
    Examples:
      |Account|
      |QAAccount|

  Scenario Outline: Verification of View Device
    Given user clicks on Device Portal menu
    Then verify Device Portal listing page
    Then User selects an account "<Account>" from global Account dropdown list
    When User Verify View Device

    @DeviceSmoke_Staging
    Examples:
      |Account|
      |QAAccount|

    @DeviceSmoke_Beta
    Examples:
      |Account|
      |BetaQAAccount|

    @DeviceSmoke_Stg3
    Examples:
      |Account|
      |QAAccount|

  Scenario Outline: Verify sorting in Device listing for the column <column>  <order>

    Given user clicks on Device Portal menu
    Then verify Device Portal listing page
    Then User selects an account "<Account>" from global Account dropdown list
    Then the column should be sorted by "<column>"

    @DeviceSmoke_Staging
    Examples:
     |Account |column|
     |QAAccount |Device Name|
      |QAAccount|Type|
      |QAAccount|SIP User Name|
     |QAAccount|Status|

    @DeviceSmoke_Beta
    Examples:
      |Account |column|
      |BetaQAAccount |Device Name|
      |BetaQAAccount|Type|
      |BetaQAAccount|SIP User Name|
      |BetaQAAccount|Status|

    @DeviceSmoke_Stg3
    Examples:
      |Account |column|
      |QAAccount |Device Name|
      |QAAccount|Type|
      |QAAccount|SIP User Name|
      |QAAccount|Status|