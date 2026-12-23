@web-api @location
Feature: Web API - cabecera Location en el 201 (QuarkManWebLocationFilter)

  Background:
    Given url karate.properties['url.base']
    * def base = call read('classpath:features/comunes/cliente.js')

  Scenario: RFC 9110 §15.3.2 - El 201 trae Location con la ruta del recurso creado
    Given path 'clientes'
    And request karate.merge(base, { nombres: 'Luis', apellidos: 'Cueva' })
    When method post
    Then status 201
    * def location = responseHeaders['Location'][0]
    # Web API envia la ruta (referencia relativa, valida segun RFC 9110), no la URL completa.
    And match location == '/security/v1/clientes/' + response.id
    Given url karate.properties['url.base']
    And path 'clientes', response.id
    When method get
    Then status 200
    And match response.nombres == 'Luis'
