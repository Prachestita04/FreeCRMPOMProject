Feature: Landing Page Feature

  Background:
    Given User is already logged into the application
      | username            | password      |
      | usales674@gmail.com | freecrm@12345 |

  Scenario: Landing page title verification
    Given user is on landing page
    When user gets the title of the page
    Then page title should be "Cogmento CRM"

  Scenario: Landing page tabs
    Given user is on landing page
    Then user gets different tabs
      | Home      |
      | Calendar  |
      | Contacts  |
      | Companies |
      | Deals     |
      | Tasks     |
      | Cases     |
      | Calls     |
      | Documents |
      | Email     |
      | Campaigns |
      | Forms     |
      | Reports   |
    And landing page tab count is 13