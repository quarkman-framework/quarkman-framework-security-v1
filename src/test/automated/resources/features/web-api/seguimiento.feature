@web-api @seguimiento
Feature: Web API - seguimiento de cada peticion (QuarkManWebMDCFilter)

  Background:
    Given url karate.properties['url.base']
    And path 'clientes'

  Scenario: Practica comun - Genera X-Correlation-Id y X-Request-Id si no vienen
    When method get
    Then status 200
    And match responseHeaders['X-Correlation-Id'][0] == '#uuid'
    And match responseHeaders['X-Request-Id'][0] == '#uuid'

  Scenario: Practica comun - Respeta el X-Correlation-Id y el X-Request-Id recibidos
    Given header X-Correlation-Id = '6f1c2a3b-4d5e-4f60-8a7b-9c0d1e2f3a4b'
    And header X-Request-Id = '0b9a8c7d-6e5f-4a3b-9c2d-1e0f9a8b7c6d'
    When method get
    Then status 200
    And match responseHeaders['X-Correlation-Id'][0] == '6f1c2a3b-4d5e-4f60-8a7b-9c0d1e2f3a4b'
    And match responseHeaders['X-Request-Id'][0] == '0b9a8c7d-6e5f-4a3b-9c2d-1e0f9a8b7c6d'

  Scenario: Practica comun - Un X-Correlation-Id que no es UUID se reemplaza por uno nuevo
    Given header X-Correlation-Id = 'no-es-uuid'
    When method get
    Then status 200
    And match responseHeaders['X-Correlation-Id'][0] == '#uuid'

  Scenario: W3C Trace Context §3.2 - Sin X-Correlation-Id usa el trace-id del traceparent
    Given header traceparent = '00-4bf92f3577b34da6a3ce929d0e0e4736-00f067aa0ba902b7-01'
    When method get
    Then status 200
    And match responseHeaders['X-Correlation-Id'][0] == '4bf92f3577b34da6a3ce929d0e0e4736'

  Scenario: W3C Trace Context §3.2.2.3 - Un traceparent invalido (trace-id en ceros) se ignora
    Given header traceparent = '00-00000000000000000000000000000000-00f067aa0ba902b7-01'
    When method get
    Then status 200
    And match responseHeaders['X-Correlation-Id'][0] == '#uuid'
