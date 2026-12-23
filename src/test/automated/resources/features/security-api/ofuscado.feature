@security-api @ofuscado
Feature: Security API - campos ofuscados en la respuesta (OWASP API3:2023)

  Background:
    Given url karate.properties['url.base']
    * def Cripto = Java.type('dev.quarkman.security.testing.QuarkManSecurityTestCrypto')
    * def Valores = Java.type('com.miempresa.automated.ValoresCifrados')

  Scenario: Los campos ofuscados del contrato salen tapados
    Given path 'clientes', 'a1b2c3d4-0000-4000-8000-000000000001'
    When method get
    Then status 200
    And match response.correos[0].correo == 'u******@ejemplo.com'
    And match response.telefonos[0].telefono == '********4321'

  Scenario Outline: Estilo <estilo> con <valor>
    Given path 'ofuscado'
    And param valor = '<valor>'
    When method get
    Then status 200
    And match response['<estilo>'] == '<esperado>'

    Examples:
      | estilo     | valor               | esperado            |
      | porDefecto | +51987654321        | ********4321        |
      | porDefecto | 12345678            | ******78            |
      | porDefecto | 12345               | ****5               |
      | porDefecto | 1234                | ****                |
      | completo   | secreto             | *******             |
      | correo     | usuario@ejemplo.com | u******@ejemplo.com |
      | correo     | a@ejemplo.com       | *@ejemplo.com       |
      | correo     | sin-arroba          | **********          |
      | tarjeta    | 4111 1111 1111 1111 | ************1111    |
      | tarjeta    | 378282246310005     | ***********0005     |
      | nombre     | Ana Torres          | A** T*****          |
      | nombre     | A                   | *                   |

  Scenario: Un valor nulo queda nulo
    Given path 'ofuscado'
    When method get
    Then status 200
    And match each karate.valuesOf(response) == null

  Scenario: RFC 9110 §13.1.2 - El ofuscado no cambia el ETag: If-None-Match responde 304
    Given path 'ofuscado'
    And param valor = 'secreto'
    When method get
    Then status 200
    * def etag = responseHeaders['ETag'][0]
    Given path 'ofuscado'
    And param valor = 'secreto'
    And header If-None-Match = etag
    When method get
    Then status 304

  Scenario: QuarkManSecurityMaskingUtil ofusca desde el codigo
    Given path 'ofuscado', 'util'
    And param valor = 'usuario@ejemplo.com'
    When method get
    Then status 200
    And match response == { maskSensitive: 'usu****************', maskEmail: 'u******@ejemplo.com', maskCard: '*******************', mask: '###############.com' }
