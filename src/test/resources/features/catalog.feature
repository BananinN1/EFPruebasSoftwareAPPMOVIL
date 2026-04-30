@catalogo
Feature: Catalogo de productos
  As a logged-in user
  I want to browse and filter the product catalog
  So I can find products I want to buy

  Background:
    Given Andrea opens the shopping Cart application
    When she enters her email "user1@test.com" and password "password1"
    And she taps the Login button

  Scenario: Ver lista de productos
    Then Andrea should see the products list

  Scenario: Buscar producto por nombre
    When Andrea searches for the product "Laptop"
    Then Andrea should see the product "Laptop HP Pavilion"

  Scenario: Filtrar productos por categoria Electronica
    When Andrea selects the "Electrónica" category filter
    Then Andrea should only see products from the "Electrónica" category