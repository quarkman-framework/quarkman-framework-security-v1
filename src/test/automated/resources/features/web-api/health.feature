@web-api @health
Feature: Web API - health check (QuarkManWebHealthCheck)

  Scenario: MicroProfile Health 4.0 - Liveness responde UP con el nombre de la aplicacion
    Given url karate.properties['url.base']
    And path 'q', 'health', 'live'
    When method get
    Then status 200
    And match response.status == 'UP'
    And match response.checks[*].name contains 'quarkman-framework-security-v1'
