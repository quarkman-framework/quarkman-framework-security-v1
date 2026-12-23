# quarkman-framework-security-v1

Proyecto de pruebas del SDK **`quarkman-security-api` 1.0.0**, armado a partir de la API de Clientes
(en memoria). El SDK cifra y ofusca los datos sensibles del JSON. Usa ademas `quarkman-web-api`, que
expone la API REST.

## Requisitos

- Java 21
- Maven 3.9 o superior (o el wrapper `mvnw`)

## Probar

```powershell
.\mvnw.cmd verify
```

Resultado esperado: `BUILD SUCCESS`, con las pruebas unitarias y las de Karate en verde.

## Que datos se protegen

| Propiedad | En la peticion | En la respuesta |
|---|---|---|
| `numeroDocumento` | cifrada | cifrada |
| `correos[].correo` | cifrada | ofuscada, estilo `EMAIL` |
| `telefonos[].telefono` | cifrada | ofuscada, estilo `DEFAULT` |

Se marcan en `openapi/openapi.yaml` con `x-qm-encryption`, `x-qm-mask` y `x-qm-mask-style`. La plantilla
`openapi-templates/server/pojo.mustache` convierte esas marcas en `@QuarkManEncrypted` y
`@QuarkManMasked`. `DatoCifrado` y `DatosOfuscados` usan las mismas anotaciones en clases escritas a mano.

## Que se prueba

| Feature | Que se comprueba | Respaldo |
|---|---|---|
| `security-api/cifrado-peticion.feature` | descifra antes de validar; 400 con un valor sin cifrar, alterado, de otra clave, de otro campo, con otro algoritmo o comprimido | RFC 7516 §5.2, RFC 8725 §3.1 y §3.6 |
| `security-api/cifrado-respuesta.feature` | JWE compacto con `dir` y `A256GCM`; vector nuevo en cada respuesta; limite de 4096 caracteres; ETag | RFC 7516 §7.1, RFC 7518 §4.5, §5.3 y §8.4 |
| `security-api/ofuscado.feature` | los cinco estilos y la clase `QuarkManSecurityMaskingUtil` | OWASP API3:2023 |
| `security-api/herramienta.feature` | cifrar y descifrar a mano en desarrollo | - |
| `security-api/desactivado.feature` | `enabled: false` | - |
| `security-api/rotacion.feature` | dos claves: la activa cifra y la anterior solo descifra | RFC 7516 §4.1.6 |

`clientes/clientes.feature` prueba las operaciones del contrato y `web-api/` las funciones de Web API del
proyecto base.

## Ejecutar la API

```powershell
.\mvnw.cmd quarkus:dev
```

Base: `http://localhost:18492/security/v1/clientes`

En desarrollo se usa la clave de pruebas del SDK, que es publica. Para cifrar un valor a mano:

```powershell
curl.exe -X POST -H "Content-Type: text/plain" -d "ABC123" "http://localhost:18492/security/v1/quarkman/dev/security/encrypt?target=ClienteRequest.numeroDocumento"
```

## Ejecutar el jar o el nativo

Fuera de desarrollo la clave es obligatoria: una clave AES de 256 bits en Base64, en la variable
`QUARKMAN_SECURITY_KEY_K1`. Sin ella la API no arranca.

```powershell
$bytes = New-Object byte[] 32
[System.Security.Cryptography.RandomNumberGenerator]::Create().GetBytes($bytes)
$env:QUARKMAN_SECURITY_KEY_K1 = [Convert]::ToBase64String($bytes)
.\mvnw.cmd clean package
java -jar target\quarkus-app\quarkus-run.jar
```

Compilacion nativa:

```powershell
.\mvnw.cmd clean package -Dnative
```

## Licencia

Apache License 2.0. Ver `LICENSE.txt`.
