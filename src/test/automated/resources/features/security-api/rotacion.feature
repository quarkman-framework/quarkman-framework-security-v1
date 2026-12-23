@security-api @rotacion
Feature: Security API - rotacion de claves (RFC 7516 §4.1.6, OWASP Cryptographic Storage)

  Background:
    Given url karate.properties['url.base']
    * def Cripto = Java.type('dev.quarkman.security.testing.QuarkManSecurityTestCrypto')
    * def Valores = Java.type('com.miempresa.automated.ValoresCifrados')

  Scenario: Cifra con la clave activa (k2)
    Given path 'cifrado'
    And param valor = 'ABC123'
    When method get
    Then status 200
    And match Valores.descifrarK2('DatoCifrado.dato', response.dato) == 'ABC123'

  Scenario: Acepta valores cifrados con la clave anterior (k1) y con la nueva (k2)
    Given path 'cifrado'
    And request { dato: '#(Cripto.encrypt("DatoCifrado.dato", "ABC123"))' }
    When method post
    Then status 200
    And match response.caracteres == 6
    Given path 'cifrado'
    And request { dato: '#(Valores.conClaveK2("DatoCifrado.dato", "ABC1234"))' }
    When method post
    Then status 200
    And match response.caracteres == 7
