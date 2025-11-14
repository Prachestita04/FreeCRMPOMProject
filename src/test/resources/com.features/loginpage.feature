Feature: Login and Home page features

  Scenario: Login page title verification
    Given user is on login page
    When user gets the title of the page
    Then page title should be "Cogmento CRM"

  Scenario: Home page title verification
    Given user is on login page
    When user enters username "usales674@gmail.com"
    When user enters password "freecrm@12345"
    And user clicks on login button
    Then user gets the title of the page
    And page title should be "Cogmento CRM"

  Scenario: Forgot password link
    Given user is on login page
    Then forgot password link should be displayed
