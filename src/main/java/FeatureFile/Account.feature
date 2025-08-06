#Author: your.email@your.domain.com
#Keywords Summary :
#Feature: List of scenarios.
#Scenario: Business rule through list of steps with arguments.
#Given: Some precondition step
#When: Some key actions
#Then: To observe outcomes or validation
#And,But: To enumerate more Given,When,Then steps
#Scenario Outline: List of steps for data-driven as an Examples and <placeholder>
#Examples: Container for s table
#Background: List of steps run before each of the scenarios
#""" (Doc Strings)
#| (Data Tables)
#@ (Tags/Labels):To group Scenarios
#<> (placeholder)
#""
## (Comments)
#Sample Feature Definition Template

Feature: Check Account
  I want to use this template for my feature file

  Background: Flow till Home Page
    Given user is on Login Page
    When enter username and pwd
    And click on login
    Then landing on homepage

  @AccountSmoke
  Scenario: Verification of Accountant page landing
    Given user clicks on account menu
#    Given user clicks on account portal
    Then verify account listing page



  @AccountSmoke
  Scenario: Verification of Account list with loadMore button Until its vanish & present once user does Reload
    Given user clicks on account menu
#    Given user clicks on account portal
    Then verify account listing page
    Then Verify Load More button
    Then Verify Refresh and Load More button is displayed



  Scenario Outline: Verification Add Account Add and Delete Account
    Given user clicks on account menu
    Then verify account listing page
    Then User Clicks Create Account button
    And user enter all the details "<accountName>","<timeZone>"
    And User click on the Add button
    Then Verify Account saved successfully
    And verify AccRecord "<accountName>" should be listed in the dynamic list
    Then Verify AddedAccount Deleted successfully "<accountName>"

    @AccountSmoke_Staging
    Examples:
      |accountName|timeZone|
      |STGTestdel|US/Central|

    @AccountSmoke_Beta
    Examples:
      |accountName|timeZone|
      |BetaTestdel|US/Central|

    @AccountSmoke_Stg3
    Examples:
      |accountName|timeZone|
      |STGThreeTestdel|US/Central|

#    @DemoSmoke_Staging
#    Examples:
#      |accountName|timeZone|
#      |STGTestdel|US/Central|


  Scenario Outline: Verification of duplicate insert on account create
    Given user clicks on account menu
#    Given user clicks on account portal
    Then verify account listing page
    Then User Clicks Create Account button
    And user enter all the details "<accountName>","<timeZone>"
    Then verify error message for duplicate entries

    @AccountSmoke_Staging
    Examples:
      |accountName|timeZone|
      |QAAccount|US/Central|

    @AccountSmoke_Beta
    Examples:
      |accountName|timeZone|
      |BetaQAAccount|US/Central|

    @AccountSmoke_Stg3
    Examples:
      |accountName|timeZone|
      | QAAccount|US/Central|

    @DemoSmoke_Staging
    Examples:
      |accountName|timeZone|
      |QAAccount|US/Central|


  Scenario Outline: Verification of Edit Account, after the update done replace with old inputs
    Given user clicks on account menu
#    Given user clicks on account portal
    Then verify account listing page
    When User Click on Edit AccDetails "<originalaccountName>","<originaltimeZone>"
    Then User Update "<UpdateAccountName>" or "<updatetimeZone>"
    And verify AccRecord "<UpdateAccountName>" should be listed in the dynamic list
#    When User Click on Edit Details "<UpdateAccountName>","<updatetimeZone>"
#    Then User Update "<originalaccountName>" or "<originaltimeZone>"
#    When User Click on Edit Details "<originalaccountName>","<originaltimeZone>"
#    Then User Update "<UpdateAccountName>" or "<updatetimeZone>"
#    And verify Record "<UpdateAccountName>" should be listed in the dynamic list
    When User Click on Edit AccDetails "<UpdateAccountName>","<updatetimeZone>"
    Then User Update "<originalaccountName>" or "<originaltimeZone>"
    #And verify Record "<accountName>" should be listed in the dynamic list
    And verify AccRecord "<originalaccountName>" should be listed in the dynamic list

    @AccountSmoke_Staging
    Examples:
      |originalaccountName|originaltimeZone|UpdateAccountName|updatetimeZone|
      |TEST Automation|US/Central|TEST AutomationUpdate|US/Mountain|

    @AccountSmoke_Beta
    Examples:
      |originalaccountName|originaltimeZone|UpdateAccountName|updatetimeZone|
      |BetaAccEdit|US/Central|BetaAccUp|US/Mountain|

    @AccountSmoke_Stg3
    Examples:
      |originalaccountName|originaltimeZone|UpdateAccountName|updatetimeZone|
      |TEST Automation|US/Central|TEST AutomationUpdate|US/Mountain|

  Scenario Outline: Verification of duplicate insert on Edit Account
    Given user clicks on account menu
#    Given user clicks on account portal
    Then verify account listing page
    When User Click on Edit AccDetails "<originalaccountName>","<originaltimeZone>"
    Then User Update duplicates "<UpdateAccountName>" or "<updatetimeZone>"
    And verify error message for duplicate entries on update

    @AccountSmoke_Staging
    Examples:
      |originalaccountName|originaltimeZone|UpdateAccountName|updatetimeZone|
      |TEST Automation|US/Central|QAAccount|US/Central|

    @AccountSmoke_Beta
    Examples:
      |originalaccountName|originaltimeZone|UpdateAccountName|updatetimeZone|
      |BetaTEST Automation|US/Central|BetaQAAccount|US/Central|

    @AccountSmoke_Stg3
    Examples:
      |originalaccountName|originaltimeZone|UpdateAccountName|updatetimeZone|
      |TEST Automation|US/Central|QAAccount|US/Central|
#  Scenario Outline: Verification of Realm max char exceed error message Edit Account
#    Given user clicks on account menu
#    Given user clicks on account portal
#    Then verify account listing page
#    When User Click on Edit Details "<originalaccountName>","<originalrealmIdentifier>","<originaltimeZone>"
#    Then User Update duplicates "<UpdateAccountName>" or "<UpdaterealmIdentifier>" or "<updatetimeZone>"
#    Then verify error message for realm identifier Char Exceed
#
#    @Account
#    Examples:
#      |originalaccountName|originalrealmIdentifier|originaltimeZone|UpdateAccountName|UpdaterealmIdentifier|updatetimeZone|
#      |TEST Automation|testauto|US/Central|TEST Automation|qaacqaacABC|US/Central|




  Scenario Outline: Verification of Account View functionality
    Given user clicks on account menu
#    Given user clicks on account portal
    Then verify account listing page
    When User Click on View AccDetails "<accountName>","<realmIdentifier>","<timeZone>"
    Then Verify Account Details "<accountName>" and "<realmIdentifier>" and "<timeZone>"

    @AccountSmoke_Staging
    Examples:
      |accountName|realmIdentifier|timeZone|
      |Test Account for View|testview.cpaaslabs.net|US/Central|

    @AccountSmoke_Beta
    Examples:
      |accountName|realmIdentifier|timeZone|
      |Beta Account for View|ayzpalp828.beta.cpaaslabs.net|US/Central|

    @AccountSmoke_Stg3
    Examples:
      |accountName|realmIdentifier|timeZone|
      |Test Account for View|testview.stg3.cpaaslabs.net|US/Central|

  @AccountSmoke
  Scenario: Verification of Error when Account Name field left Empty on Create
    Given user clicks on account menu
#    Given user clicks on account portal
    Then verify account listing page
    Then User Clicks Create Account button
    Then CLick on the filed Account name and focus out
    Then Verify error message on leaving account name empty


  Scenario Outline: Verification of Error when Account Name field left Empty on Edit
    Given user clicks on account menu
    Then verify account listing page
    When User Click on Edit AccDetails "<originalaccountName>"
    Then Clear the field Account name and focus out
    Then Verify error message on leaving account name empty

  @AccountSmoke_Staging
    Examples:
      |originalaccountName|
      |QAAccount|

    @AccountSmoke_Beta
    Examples:
      |originalaccountName|
      |BetaQAAccount|

    @AccountSmoke_Stg3
    Examples:
      |originalaccountName|
      |QAAccount|
#  @Account
#  Scenario: Verification of Error when Realm Identifier field left Empty On Create
#    Given user clicks on account menu
##    Given user clicks on account portal
#    Then verify account listing page
#    Then User Clicks Create Account button
#    Then CLick on the filed Realm Identifier and focus out
#    Then Verify error message on leaving Realm Identifier empty


#  Scenario Outline: Verification of Error when Account Realm field left Empty on Edit
#    Given user clicks on account menu
#    Then verify account listing page
#    When User Click on Edit Details "<originalaccountName>"
#    Then Clear the field Account Realm and focus out
#    Then Verify error message on leaving Realm Identifier empty
#
#    @Account
#    Examples:
#      |originalaccountName|
#      |QAAccount|


  @AccountSmoke
  Scenario: Verification of Error when Timezone not selected
    Given user clicks on account menu
#    Given user clicks on account portal
    Then verify account listing page
    Then User Clicks Create Account button
    Then CLick on the filed Timezone and focus out
    Then Verify error message on not selecting any Timezone

  @AccountSmoke
  Scenario Outline: Verify sorting in Account listing for the column <column>  <order>
  #the <column> column in <order> order
    Given user clicks on account menu
#    Given user clicks on account portal
    Then verify account listing page
    Then the column should be sorted by "<column>"


    Examples:
      |column|
      |Name|
      |Realm|
      |Unique ID|
