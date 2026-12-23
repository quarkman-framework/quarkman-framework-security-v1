function fn() {
  // Cuerpo de ejemplo de un cliente con sus datos sensibles cifrados, como los enviaria quien
  // consume la API. Cada valor se cifra para su propiedad (Esquema.propiedad).
  var Cripto = Java.type('dev.quarkman.security.testing.QuarkManSecurityTestCrypto');
  var cliente = karate.read('classpath:features/comunes/cliente.json');
  cliente.numeroDocumento = Cripto.encrypt('ClienteRequest.numeroDocumento', cliente.numeroDocumento);
  cliente.telefonos[0].telefono =
    Cripto.encrypt('ClienteTelefonosRequest.telefono', cliente.telefonos[0].telefono);
  cliente.correos[0].correo =
    Cripto.encrypt('ClienteCorreosRequest.correo', cliente.correos[0].correo);
  return cliente;
}
