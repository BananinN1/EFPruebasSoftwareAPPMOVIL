@checkout
Feature: Proceso de compra
  As a logged-in user
  I want to complete my purchase
  So I can receive my products

  Background:
    Given Andrea opens the shopping Cart application
    When she enters her email "user1@test.com" and password "password1"
    And she taps the Login button

  Scenario: Completar compra exitosamente
    When Andrea adds a product to the cart
    And Andrea navigates to the cart
    And Andrea proceeds to checkout
    And Andrea selects a payment option
    And Andrea confirms the purchase
    Then Andrea should see the order confirmed message

  Scenario: Carrito vacio no permite checkout
    When Andrea navigates to the cart
    Then Andrea should see the empty cart message

  Scenario: No se puede completar compra sin seleccionar pago
    When Andrea adds a product to the cart
    And Andrea navigates to the cart
    And Andrea proceeds to checkout
    And Andrea confirms the purchase without selecting payment
    Then Andrea should not see the order confirmed message