Feature: Amazon Guest Shopping

  Scenario: Search iPhone and click on first item
    Given user launches amazon website
    When user searches for "iPhone"
    Then user validates iphone displayed and then clicks it
    
    