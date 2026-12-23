@web-api @paginacion
Feature: Web API - paginacion limit/offset y page/size con cabecera Link

  Background:
    Given url karate.properties['url.base']
    * def crear = function(i){ karate.call('classpath:features/web-api/crear-cliente.feature', { n: i }) }
    * karate.repeat(12, crear)

  Scenario: RFC 8288 §3 - Sin parametros usa el default del contrato y arma next, first y last
    Given path 'clientes'
    When method get
    Then status 200
    * def total = parseInt(responseHeaders['X-Total-Count'][0])
    And assert total >= 12
    And match response == '#[10]'
    * def link = responseHeaders['Link'][0]
    And match link contains 'offset=10&limit=10>; rel="next"'
    And match link contains 'offset=0&limit=10>; rel="first"'
    And match link contains 'rel="last"'
    And match link !contains 'rel="prev"'

  Scenario: RFC 8288 §3 - Una pagina intermedia trae prev y next
    Given path 'clientes'
    And param limit = 2
    And param offset = 2
    When method get
    Then status 200
    And match response == '#[2]'
    * def link = responseHeaders['Link'][0]
    And match link contains 'offset=4&limit=2>; rel="next"'
    And match link contains 'offset=0&limit=2>; rel="prev"'

  Scenario: RFC 8288 §3 - La ultima pagina no trae next
    Given path 'clientes'
    And param limit = 50
    When method get
    Then status 200
    * def total = parseInt(responseHeaders['X-Total-Count'][0])
    * def ultimo = Math.floor((total - 1) / 5) * 5
    Given path 'clientes'
    And param limit = 5
    And param offset = ultimo
    When method get
    Then status 200
    And match responseHeaders['Link'][0] !contains 'rel="next"'
    And match responseHeaders['Link'][0] contains 'offset=' + ultimo + '&limit=5>; rel="last"'

  Scenario: OpenAPI 3.0 + Bean Validation - Un limit mayor al maximum del contrato responde 400
    Given path 'clientes'
    And param limit = 51
    When method get
    Then status 400

  Scenario: RFC 8288 §3 - page/size sin parametros usa page 0 y el size por defecto del contrato
    Given path 'clientes', 'paginas'
    When method get
    Then status 200
    * def total = parseInt(responseHeaders['X-Total-Count'][0])
    And assert total >= 12
    And match response == '#[5]'
    * def ultima = Math.ceil(total / 5) - 1
    * def link = responseHeaders['Link'][0]
    And match link contains 'page=1&size=5>; rel="next"'
    And match link contains 'page=0&size=5>; rel="first"'
    And match link contains 'page=' + ultima + '&size=5>; rel="last"'
    And match link !contains 'rel="prev"'

  Scenario: RFC 8288 §3 - page/size en una pagina intermedia trae prev y next
    Given path 'clientes', 'paginas'
    And param page = 2
    And param size = 3
    When method get
    Then status 200
    And match response == '#[3]'
    * def link = responseHeaders['Link'][0]
    And match link contains 'page=3&size=3>; rel="next"'
    And match link contains 'page=1&size=3>; rel="prev"'
    And match link contains 'page=0&size=3>; rel="first"'

  Scenario: RFC 8288 §3 - page/size en la ultima pagina no trae next
    Given path 'clientes', 'paginas'
    When method get
    Then status 200
    * def total = parseInt(responseHeaders['X-Total-Count'][0])
    * def ultima = Math.ceil(total / 5) - 1
    Given path 'clientes', 'paginas'
    And param page = ultima
    And param size = 5
    When method get
    Then status 200
    And match response == '#[_ > 0]'
    * def link = responseHeaders['Link'][0]
    And match link !contains 'rel="next"'
    And match link contains 'page=' + (ultima - 1) + '&size=5>; rel="prev"'
    And match link contains 'page=' + ultima + '&size=5>; rel="last"'

  Scenario: RFC 8288 §3 y RFC 9110 §15.3.1 - page/size con una pagina fuera de rango responde 200 vacio
    Given path 'clientes', 'paginas'
    And param page = 999
    And param size = 5
    When method get
    Then status 200
    And match response == '#[0]'
    * def total = parseInt(responseHeaders['X-Total-Count'][0])
    * def ultima = Math.ceil(total / 5) - 1
    * def link = responseHeaders['Link'][0]
    And match link !contains 'rel="next"'
    And match link contains 'page=0&size=5>; rel="first"'
    And match link contains 'page=' + ultima + '&size=5>; rel="last"'

  Scenario: OpenAPI 3.0 + Bean Validation - Un size mayor al maximum del contrato responde 400
    Given path 'clientes', 'paginas'
    And param size = 21
    When method get
    Then status 400

  Scenario: OpenAPI 3.0 + Bean Validation - Un page menor al minimum del contrato responde 400
    Given path 'clientes', 'paginas'
    And param page = -1
    When method get
    Then status 400
