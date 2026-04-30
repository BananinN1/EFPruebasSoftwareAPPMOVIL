@logout
Feature: Cerrar sesion
  As a logged-in user
  I want to logout
  So I can close my session

  Background:
    Given Andrea opens the shopping Cart application
    When she enters her email "user1@test.com" and password "password1"
    And she taps the Login button

  Scenario: Logout exitoso
    When Andrea navigates to her profile
    And Andrea taps logout
    And Andrea confirms logout
    Then Andrea should see the login screen