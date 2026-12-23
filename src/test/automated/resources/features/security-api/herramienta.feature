@security-api @herramienta
Feature: Security API - herramienta de desarrollo para cifrar y descifrar

  Background:
    Given url karate.properties['url.base']
    * def Cripto = Java.type('dev.quarkman.security.testing.QuarkManSecurityTestCrypto')
    * def Valores = Java.type('com.miempresa.automated.ValoresCifrados')
    * configure headers = { 'Content-Type': 'text/plain' }

  Scenario: Cifra y descifra un valor para una propiedad
    Given path 'quarkman', 'dev', 'security', 'encrypt'
    And param target = 'ClienteRequest.numeroDocumento'
    And request 'ABC123'
    When method post
    Then status 200
    * def cifrado = response
    And match Cripto.decrypt('ClienteRequest.numeroDocumento', cifrado) == 'ABC123'
    Given path 'quarkman', 'dev', 'security', 'decrypt'
    And param target = 'ClienteRequest.numeroDocumento'
    And request cifrado
    When method post
    Then status 200
    And match response == 'ABC123'

  Scenario: Sin target responde 400
    Given path 'quarkman', 'dev', 'security', 'encrypt'
    And request 'ABC123'
    When method post
    Then status 400
    And match response contains 'target'

  Scenario: Descifrar para otra propiedad responde 400
    Given path 'quarkman', 'dev', 'security', 'decrypt'
    And param target = 'ClienteRequest.nombres'
    And request Cripto.encrypt('ClienteRequest.numeroDocumento', 'ABC123')
    When method post
    Then status 400

  Scenario: Descifrar un texto que no es JWE responde 400
    Given path 'quarkman', 'dev', 'security', 'decrypt'
    And param target = 'ClienteRequest.numeroDocumento'
    And request 'abc'
    When method post
    Then status 400

  Scenario: Comportamiento 1.0.0 - Cifrar un cuerpo vacio responde 500 (correcto: 400, RFC 9110 §15.5.1)
    Given path 'quarkman', 'dev', 'security', 'encrypt'
    And param target = 'ClienteRequest.numeroDocumento'
    And request ''
    When method post
    Then status 500
