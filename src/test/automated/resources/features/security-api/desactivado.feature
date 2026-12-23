@security-api @desactivado
Feature: Security API - enabled false (solo desarrollo y pruebas)

  Background:
    Given url karate.properties['url.base']

  Scenario: Los campos viajan sin cifrar y sin ofuscar
    Given path 'clientes'
    And request read('classpath:features/comunes/cliente.json')
    When method post
    Then status 201
    And match response.numeroDocumento == 'ABC173'
    And match response.correos[0].correo == 'usuario@ejemplo.com'
    And match response.telefonos[0].telefono == '+51987654321'

  Scenario: La herramienta de desarrollo no responde
    Given path 'quarkman', 'dev', 'security', 'encrypt'
    And param target = 'ClienteRequest.numeroDocumento'
    And header Content-Type = 'text/plain'
    And request 'ABC123'
    When method post
    Then status 404
