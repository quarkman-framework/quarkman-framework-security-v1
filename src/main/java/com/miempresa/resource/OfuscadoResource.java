package com.miempresa.resource;

import com.miempresa.dto.DatosOfuscados;
import dev.quarkman.security.annotation.QuarkManMaskStyle;
import dev.quarkman.security.util.QuarkManSecurityMaskingUtil;
import jakarta.validation.constraints.NotNull;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import java.util.Map;

/**
 * <b>Class</b>: OfuscadoResource<br/>
 * <b>Description</b>: Prueba los estilos de ofuscado con una clase escrita a mano y los metodos de
 *     {@link QuarkManSecurityMaskingUtil}.<br/>
 * <b>Copyright</b>: &copy; 2026 Luis Gustavo Cueva Basso. Licencia Apache 2.0 --
 *     ver LICENSE.txt en la raiz del proyecto.<br/>
 * <b>Company</b>: QuarkMan Platform<br/>
 */
@Path("/ofuscado")
@Produces(MediaType.APPLICATION_JSON)
public class OfuscadoResource {

  private static final int VISIBLES = 3;

  /** Responde el valor con cada estilo de la anotacion. */
  @GET
  public DatosOfuscados estilos(@QueryParam("valor") String valor) {
    return DatosOfuscados.de(valor);
  }

  /** Ofusca el valor con cada metodo de la clase de utilidad. */
  @GET
  @Path("/util")
  public Map<String, String> util(@QueryParam("valor") @NotNull String valor) {
    return Map.of(
        "maskSensitive", QuarkManSecurityMaskingUtil.maskSensitive(valor, VISIBLES),
        "maskEmail", QuarkManSecurityMaskingUtil.maskEmail(valor),
        "maskCard", QuarkManSecurityMaskingUtil.maskCard(valor),
        "mask", QuarkManSecurityMaskingUtil.mask(valor, QuarkManMaskStyle.DEFAULT, '#'));
  }
}
