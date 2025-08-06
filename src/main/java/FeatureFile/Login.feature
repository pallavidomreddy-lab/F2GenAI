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

Feature: login Scenarios
  I want to use this template for my feature file

  @Smoke
  Scenario: check login
    Given user is on Login Page
    When enter username and pwd
    And click on login
    Then landing on homepage
#    And Logout from application

  @Smoke @excludeFromAfterHook
  Scenario: check login with invalid Password
      Given user is on Login Page
      When enter Valid username and invalid password
      And  click on login
      Then user should get valid error message

#  @excludeFromAfterHook
  @Smoke @excludeFromAfterHook
  Scenario: check login with invalid Username
    Given user is on Login Page
    When enter Valid password and invalid username
    And  click on login
    Then user should get valid error message

  @Smoke @excludeFromAfterHook
  Scenario: check login with Email Empty
    Given user is on Login Page
    When Leave Email empty and Enter Password
    Then user should get  error message for Email Requirement

  @Smoke @excludeFromAfterHook
  Scenario: check login with Password Empty
    Given user is on Login Page
    When Enter Email and Leave Password empty
    Then user should get  error message for Password Requirement

  @Smoke @excludeFromAfterHook
  Scenario: check Register page landing from login page
    Given user is on Login Page
    When User click on Register link from login page
    Then user redirect to Register page
    When User click on SignIn link on Register page
    Then User redirects to login page

  @Smoke @excludeFromAfterHook
  Scenario: check ForgotPwd page landing from login page
    Given user is on Login Page
    When User click on ForgotPwd link from login page
    Then user redirect to ForgotPwd page

  @Smoke @excludeFromAfterHook
  Scenario: check Pwd visibility with eye icon click on login page
    Given user is on Login Page
    When enter username and pwd
    Then user clicks on eye icon for Pwd visibility
   
   
   