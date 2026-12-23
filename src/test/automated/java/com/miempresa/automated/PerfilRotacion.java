package com.miempresa.automated;

import dev.quarkman.security.key.QuarkManSecurityDevKey;
import io.quarkus.test.junit.QuarkusTestProfile;
import java.util.Map;

/**
 * <b>Class</b>: PerfilRotacion<br/>
 * <b>Description</b>: Dos claves: k2 cifra y k1 solo descifra.<br/>
 * <b>Copyright</b>: &copy; 2026 Luis Gustavo Cueva Basso. Licencia Apache 2.0 --
 *     ver LICENSE.txt en la raiz del proyecto.<br/>
 * <b>Company</b>: QuarkMan Platform<br/>
 */
public class PerfilRotacion implements QuarkusTestProfile {

  @Override
  public Map<String, String> getConfigOverrides() {
    return Map.of(
        "quarkman.security-api.active-key-id", "k2",
        "quarkman.security-api.local.keys.k1", QuarkManSecurityDevKey.BASE64,
        "quarkman.security-api.local.keys.k2", ValoresCifrados.CLAVE_K2);
  }
}
