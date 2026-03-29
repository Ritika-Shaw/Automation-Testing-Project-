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
@tag
Feature: This is Linkedin Settings feature
         Account Preferences , Visibility and sign In & security feature

  Background: 
      Given User needs to be on LinkedIn Home page
      When User clicks Sign In button
      And User enters "ritikashaw190@gmail.com" and "Dibirinenari@67"
      And User clicks Sign In button after entering credentials
      Then User lands on LinkedIn Home page        
         
  @positiveSettingsPage
  Scenario: User navigates to the settings page
   Given User needs to be on LinkedIn Settings Page
   When User click on the settings button
   Then User is navigated to the settings page
   
   @positiveJobSearch
   Scenario: User want to change the job Search notification 
   Given User needs to be on LinkedIn Settings Page
   When User click on Searching for a job
   And User click on job notification button
   Then the notification is ON.
   

  @positiveDisplayMode
  Scenario: User want to change the display mode of the Profile
    Given User needs to be on LinkedIn Settings Page
    When User click on Account Preferences
    And  clicks on Display 
    And  User selects its own desired display mode
    Then User should see the content displayed in the chosen mode
    
  @negativeProfileInformation 
  Scenario: User unable to save the Profile Information 
  Given User needs to be on LinkedIn Settings Page
  When  User click on Account Preferences
  And  click on Profile Information
  And  click on Save option
  Then User unable to save without filling Industry information
    
    
   @positiveChangePassword
    Scenario Outline: Change passkeys successfully
    Given User needs to be on LinkedIn Settings Page
    When User click on Sign in & security
    And User navigate to the Passkeys section
    And User click create Passkey
    And User need to enter <sheetNo> and <rowNo> 
    Then User confirm the new password
     Examples: 
      |sheetNo|rowNo|
      |   0   |  0  |
     
     
    