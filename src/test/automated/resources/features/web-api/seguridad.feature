@web-api @seguridad
Feature: Web API - cabeceras de seguridad y tipo de contenido

  Background:
    Given url karate.properties['url.base']
    And path 'clientes'

  Scenario: OWASP REST Security - Cache-Control, X-Content-Type-Options y sin Server ni X-Powered-By
    When method get
    Then status 200
    And match responseHeaders['Cache-Control'][0] == 'no-store'
    And match responseHeaders['X-Content-Type-Options'][0] == 'nosniff'
    And match responseHeaders['Server'] == '#notpresent'
    And match responseHeaders['X-Powered-By'] == '#notpresent'

  Scenario: RFC 6797 §7.2 - Strict-Transport-Security no se envia por http
    When method get
    Then status 200
    And match responseHeaders['Strict-Transport-Security'] == '#notpresent'

  Scenario: RFC 9110 §8.3 - La respuesta declara Content-Type application/json
    When method get
    Then status 200
    And match responseHeaders['Content-Type'][0] contains 'application/json'
