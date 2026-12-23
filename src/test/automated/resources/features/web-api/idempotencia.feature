@web-api @idempotencia
Feature: Web API - reintentos seguros con Idempotency-Key

  Background:
    Given url karate.properties['url.base']
    * def base = call read('classpath:features/comunes/cliente.js')
    * def cliente = karate.merge(base, { nombres: 'Luis', apellidos: 'Cueva' })
    * def clave = java.util.UUID.randomUUID() + ''

  Scenario: Borrador IETF Idempotency-Key §2.6 - La misma clave repite la respuesta sin crear otro recurso
    Given path 'clientes', 'estadisticas'
    When method get
    * def antes = response.total
    Given path 'clientes'
    And header Idempotency-Key = clave
    And request cliente
    When method post
    Then status 201
    * def primero = response.id
    Given path 'clientes'
    And header Idempotency-Key = clave
    And request cliente
    When method post
    Then status 201
    And match response.id == primero
    And match responseHeaders['Idempotency-Replayed'][0] == 'true'
    # Nota: la respuesta repetida no trae Location.
    Given path 'clientes', 'estadisticas'
    When method get
    And match response.total == antes + 1

  Scenario: Borrador IETF Idempotency-Key §2.7 - La misma clave con otro cuerpo responde 422
    Given path 'clientes'
    And header Idempotency-Key = clave
    And request cliente
    When method post
    Then status 201
    Given path 'clientes'
    And header Idempotency-Key = clave
    And request karate.merge(base, { nombres: 'Otro', apellidos: 'Cliente' })
    When method post
    Then status 422

  Scenario: RFC 9110 §9.2.2 - Sin Idempotency-Key el POST no es idempotente
    Given path 'clientes'
    And request cliente
    When method post
    Then status 201
    * def primero = response.id
    Given path 'clientes'
    And request cliente
    When method post
    Then status 201
    And match response.id != primero
    And match responseHeaders['Idempotency-Replayed'] == '#notpresent'

  Scenario: Borrador IETF Idempotency-Key §2.7 - Una clave invalida responde 400
    * def larga = karate.repeat(256, function(){ return 'a' }).join('')
    Given path 'clientes'
    And header Idempotency-Key = larga
    And request cliente
    When method post
    Then status 400
