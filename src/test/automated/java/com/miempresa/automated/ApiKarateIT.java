package com.miempresa.automated;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.intuit.karate.Results;
import com.intuit.karate.Runner;
import io.quarkus.test.common.http.TestHTTPResource;
import io.quarkus.test.junit.QuarkusTest;
import java.net.URL;
import org.junit.jupiter.api.Test;

/**
 * <b>Class</b>: ApiKarateIT<br/>
 * <b>Description</b>: Pruebas automatizadas con Karate contra la API levantada por Quarkus
 *     (carpeta src/test/automated, Failsafe en {@code mvn verify}). Corre todos los features menos
 *     los que necesitan otra configuracion.<br/>
 * <b>Copyright</b>: &copy; 2026 Luis Gustavo Cueva Basso. Licencia Apache 2.0 --
 *     ver LICENSE.txt en la raiz del proyecto.<br/>
 * <b>Company</b>: QuarkMan Platform<br/>
 */
@QuarkusTest
class ApiKarateIT {

  @TestHTTPResource("/")
  URL urlBase;

  @Test
  void featuresDelContrato() {
    Results resultados = Runner.path("classpath:features")
        .tags("~@desactivado", "~@rotacion")
        .systemProperty("url.base", urlBase.toString())
        .parallel(1);
    assertEquals(0, resultados.getFailCount(), resultados.getErrorMessages());
  }
}
