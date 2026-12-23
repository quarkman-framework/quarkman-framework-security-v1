package com.miempresa.automated;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.intuit.karate.Results;
import com.intuit.karate.Runner;
import io.quarkus.test.common.http.TestHTTPResource;
import io.quarkus.test.junit.QuarkusTest;
import io.quarkus.test.junit.TestProfile;
import java.net.URL;
import org.junit.jupiter.api.Test;

/**
 * <b>Class</b>: DesactivadoKarateIT<br/>
 * <b>Description</b>: Pruebas de Karate con Security API apagado.<br/>
 * <b>Copyright</b>: &copy; 2026 Luis Gustavo Cueva Basso. Licencia Apache 2.0 --
 *     ver LICENSE.txt en la raiz del proyecto.<br/>
 * <b>Company</b>: QuarkMan Platform<br/>
 */
@QuarkusTest
@TestProfile(PerfilDesactivado.class)
class DesactivadoKarateIT {

  @TestHTTPResource("/")
  URL urlBase;

  @Test
  void features() {
    Results resultados = Runner.path("classpath:features")
        .tags("@desactivado")
        .systemProperty("url.base", urlBase.toString())
        .parallel(1);
    assertEquals(0, resultados.getFailCount(), resultados.getErrorMessages());
  }
}
