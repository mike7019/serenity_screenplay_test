Feature: Login on the serenity website

  Scenario: Successfully login on the website
    Given that Tatiana was on the website
    When she attempts to login with credentials
    Then she will see the dashboard on the screen