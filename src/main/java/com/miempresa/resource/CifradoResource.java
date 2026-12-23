package com.miempresa.resource;

import com.miempresa.dto.DatoCifrado;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import java.util.Map;

/**
 * <b>Class</b>: CifradoResource<br/>
 * <b>Description</b>: Prueba el cifrado con una clase escrita a mano: responder un valor cifrado,
 *     recibirlo y llegar al largo maximo.<br/>
 * <b>Copyright</b>: &copy; 2026 Luis Gustavo Cueva Basso. Licencia Apache 2.0 --
 *     ver LICENSE.txt en la raiz del proyecto.<br/>
 * <b>Company</b>: QuarkMan Platform<br/>
 */
@Path("/cifrado")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CifradoResource {

  /** Responde el valor cifrado. */
  @GET
  public DatoCifrado responder(@QueryParam("valor") String valor) {
    return new DatoCifrado(valor);
  }

  /** Responde cifrado un texto del largo indicado. */
  @GET
  @Path("/largo")
  public DatoCifrado responderLargo(
      @QueryParam("caracteres") @NotNull @Min(1) @Max(10_000) Integer caracteres) {
    return new DatoCifrado("a".repeat(caracteres));
  }

  /** Recibe el valor cifrado y responde cuantos caracteres tiene descifrado. */
  @POST
  public Map<String, Integer> recibir(@NotNull DatoCifrado dato) {
    return Map.of("caracteres", dato.dato() == null ? 0 : dato.dato().length());
  }
}
