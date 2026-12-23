package com.miempresa.automated;

import io.quarkus.test.junit.QuarkusTestProfile;
import java.util.Map;

/**
 * <b>Class</b>: PerfilDesactivado<br/>
 * <b>Description</b>: Security API apagado ({@code enabled: false}).<br/>
 * <b>Copyright</b>: &copy; 2026 Luis Gustavo Cueva Basso. Licencia Apache 2.0 --
 *     ver LICENSE.txt en la raiz del proyecto.<br/>
 * <b>Company</b>: QuarkMan Platform<br/>
 */
public class PerfilDesactivado implements QuarkusTestProfile {

  @Override
  public Map<String, String> getConfigOverrides() {
    return Map.of("quarkman.security-api.enabled", "false");
  }
}
