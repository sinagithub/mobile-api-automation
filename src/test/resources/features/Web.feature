Feature: Web Cases are tested

  @webCase1 @web

  Scenario: User enters unit price and amount then total price is calculated on exchange page
    Given User is navigated to homepage
    And Homepage is loaded successfully
    And "DECLINE" button clicked on cookie popup on Homepage
    And User clicks markets link on Homepage
    And User clicks FAN link on Markets page
    And User selects Token in the row number "3"
    When User enters current price on price input
    And User enters amount as "5"
    Then Total price calculated correctly for given values

  @webCase2
  Scenario: User sees error when logging in with valid phone and invalid password
    Given User is navigated to homepage
    And Homepage is loaded successfully
    And "DECLINE" button clicked on cookie popup on Homepage
    And User clicks login button in the the menu on Homepage
    And User enters "VALID" phone number
    And User enters invalid password
    When User clicks Login button on Login Page
    Then User sees error for invalid password or phone number

  @webCase2
  Scenario: User sees error when logging in with invalid phone number and invalid password
    Given User is navigated to homepage
    And Homepage is loaded successfully
    And "DECLINE" button clicked on cookie popup on Homepage
    And User clicks login button in the the menu on Homepage
    And User enters "INVALID" phone number
    And User enters invalid password
    When User clicks Login button on Login Page
    Then User sees error for phone number

