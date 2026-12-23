@clientes
Feature: API de Clientes (operaciones del contrato)

  Background:
    Given url karate.properties['url.base']
    * def base = call read('classpath:features/comunes/cliente.js')
    * def cliente = karate.merge(base, { nombres: 'Ana', apellidos: 'Torres' })

  Scenario: Crear, obtener, actualizar y eliminar un cliente
    Given path 'clientes'
    And request cliente
    When method post
    Then status 201
    And match response.id == '#uuid'
    * def id = response.id
    Given path 'clientes', id
    When method get
    Then status 200
    And match response.nombres == 'Ana'
    Given path 'clientes', id
    And request karate.merge(base, { nombres: 'Eva', apellidos: 'Torres' })
    When method put
    Then status 200
    And match response.nombres == 'Eva'
    Given path 'clientes', id
    When method delete
    Then status 204
    Given path 'clientes', id
    When method get
    Then status 404

  Scenario: OpenAPI 3.0 + Bean Validation - Request invalido responde 400
    Given path 'clientes'
    And request karate.merge(base, { nombres: '', apellidos: 'Torres' })
    When method post
    Then status 400

  Scenario: Actualizar o eliminar un cliente inexistente responde 404
    Given path 'clientes', '3fa85f64-5717-4562-b3fc-2c963f66afa6'
    And request cliente
    When method put
    Then status 404
    Given path 'clientes', '3fa85f64-5717-4562-b3fc-2c963f66afa6'
    When method delete
    Then status 404
