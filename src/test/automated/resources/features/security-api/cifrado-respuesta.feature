@security-api @cifrado-respuesta
Feature: Security API - campos cifrados en la respuesta

  Background:
    Given url karate.properties['url.base']
    * def Cripto = Java.type('dev.quarkman.security.testing.QuarkManSecurityTestCrypto')
    * def Valores = Java.type('com.miempresa.automated.ValoresCifrados')

  Scenario: RFC 7516 §7.1 y RFC 7518 §4.5 y §5.3 - El campo sale como JWE compacto con dir y A256GCM
    Given path 'cifrado'
    And param valor = 'ABC123'
    When method get
    Then status 200
    * def partes = response.dato.split('.')
    And match partes == '#[5]'
    And match partes[1] == ''
    * def cabecera = new java.lang.String(java.util.Base64.getUrlDecoder().decode(partes[0]), 'UTF-8')
    And match karate.fromString(cabecera) == { alg: 'dir', enc: 'A256GCM', kid: 'k1', qm: 'DatoCifrado.dato' }
    And match Cripto.decrypt('DatoCifrado.dato', response.dato) == 'ABC123'

  Scenario: RFC 7518 §8.4 - El mismo valor sale distinto en cada respuesta (vector nuevo)
    Given path 'cifrado'
    And param valor = 'ABC123'
    When method get
    * def primero = response.dato
    Given path 'cifrado'
    And param valor = 'ABC123'
    When method get
    Then status 200
    And match response.dato != primero

  Scenario: Los campos cifrados del contrato salen cifrados en un listado
    Given path 'clientes'
    And param limit = 3
    When method get
    Then status 200
    And match each response[*].numeroDocumento == '#regex eyJ.+\\.\\..+'

  Scenario: Un valor nulo no se cifra
    Given path 'cifrado'
    When method get
    Then status 200
    And match response.dato == null

  Scenario: Limite de 4096 caracteres por valor
    Given path 'cifrado', 'largo'
    And param caracteres = 4096
    When method get
    Then status 200
    And assert Cripto.decrypt('DatoCifrado.dato', response.dato).length == 4096
    Given path 'cifrado', 'largo'
    And param caracteres = 4097
    When method get
    Then status 500

  Scenario: Comportamiento 1.0.0 - El ETag cambia en cada GET si hay un campo cifrado (RFC 9110 §13.1.2)
    Given path 'cifrado'
    And param valor = 'ABC123'
    When method get
    Then status 200
    * def etag = responseHeaders['ETag'][0]
    Given path 'cifrado'
    And param valor = 'ABC123'
    And header If-None-Match = etag
    When method get
    Then status 200
    And match responseHeaders['ETag'][0] != etag

  Scenario: @QuarkManWebNoEtag quita el ETag en una operacion con campos cifrados
    Given path 'clientes', 'a1b2c3d4-0000-4000-8000-000000000001'
    When method get
    Then status 200
    And match responseHeaders['ETag'] == '#notpresent'
