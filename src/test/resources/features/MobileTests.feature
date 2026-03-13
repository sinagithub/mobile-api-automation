@mobile
Feature: Search, Filter, Sort and Product detail tests

  Scenario: Go to Seller Option Should exist for searched Product
    When User searches for "Laptop" on Home Screen
    Then User should see search results successfully
    When User filters results for resolution as "4K"
    And User sorts products for Price in descending order
    And User clicks 10th product
    And User clicks Go To Product button
    Then Go to Seller button should exist
