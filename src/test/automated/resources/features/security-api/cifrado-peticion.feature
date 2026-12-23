@security-api @cifrado-peticion
Feature: Security API - campos cifrados en la peticion

  Background:
    Given url karate.properties['url.base']
    * def Cripto = Java.type('dev.quarkman.security.testing.QuarkManSecurityTestCrypto')
    * def Valores = Java.type('com.miempresa.automated.ValoresCifrados')
    * def base = call read('classpath:features/comunes/cliente.js')
    * def destino = 'ClienteRequest.numeroDocumento'

  Scenario: RFC 7516 §5.2 - Los campos cifrados se descifran antes de validar y de llegar al resource
    Given path 'clientes'
    And request base
    When method post
    Then status 201
    And match Cripto.decrypt('ClienteResponse.numeroDocumento', response.numeroDocumento) == 'ABC173'

  Scenario: OpenAPI 3.0 + Bean Validation - La validacion se hace sobre el valor descifrado
    Given path 'clientes'
    And request karate.merge(base, { numeroDocumento: Cripto.encrypt(destino, 'X-1') })
    When method post
    Then status 400
    And match response.violations[*].field contains 'crearCliente.clienteRequest.numeroDocumento'
    And match karate.toString(response) !contains 'X-1'

  Scenario Outline: <respaldo> - <caso> responde 400 sin decir el motivo
    * def valor = <valor>
    Given path 'clientes'
    And request karate.merge(base, { numeroDocumento: valor })
    When method post
    Then status 400
    And match response == ''

    Examples:
      | respaldo         | caso                              | valor                                             |
      | RFC 7516 §5.2    | un valor sin cifrar               | 'ABC173'                                          |
      | RFC 7516 §5.2    | un texto cifrado alterado         | Valores.alterado(base.numeroDocumento)            |
      | RFC 7516 §5.2    | un valor cifrado con otra clave   | Valores.conOtraClave(destino, 'ABC173')           |
      | RFC 7516 §4.1.6  | un kid que la API no conoce       | Valores.conClaveK2(destino, 'ABC173')             |
      | RFC 8725 §3.1    | otro algoritmo de cifrado         | Valores.conOtroAlgoritmo(destino, 'ABC173')       |
      | RFC 8725 §3.6    | un valor comprimido               | Valores.comprimido(destino, 'ABC173')             |
      | RFC 7516 §5.1    | el valor cifrado para otro campo  | Cripto.encrypt('ClienteRequest.nombres', 'ABC173') |
      | RFC 9110 §15.5.1 | un numero en vez de texto         | 123456                                            |

  Scenario: Un texto vacio no se descifra: lo rechaza la validacion del contrato
    Given path 'clientes'
    And request karate.merge(base, { numeroDocumento: '' })
    When method post
    Then status 400
    And match response.violations == '#[_ > 0]'

  Scenario: El cifrado funciona tambien con una clase escrita a mano
    Given path 'cifrado'
    And request { dato: '#(Cripto.encrypt("DatoCifrado.dato", "hola ñ"))' }
    When method post
    Then status 200
    And match response == { caracteres: 6 }

  Scenario: Un texto vacio o nulo pasa sin descifrar si la clase no lo valida
    Given path 'cifrado'
    And request { dato: '' }
    When method post
    Then status 200
    And match response == { caracteres: 0 }
    Given path 'cifrado'
    And request { dato: null }
    When method post
    Then status 200
    And match response == { caracteres: 0 }
