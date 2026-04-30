Feature: Login on the serenity website

  #antecendente o requisito para la prueba posterior
  Background:
  Scenario: Successfully login on the website
    Given that Tatiana was on the website
    When she attempts to login with credentials
    Then she will see the dashboard on the screen

  Scenario: Create a new business unit
    When Tatiana attempts create a new business unit
    Then she will see the business unit created on screen