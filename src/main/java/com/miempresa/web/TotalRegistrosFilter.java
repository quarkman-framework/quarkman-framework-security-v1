package com.miempresa.web;

import jakarta.annotation.Priority;
import jakarta.inject.Inject;
import jakarta.ws.rs.Priorities;
import jakarta.ws.rs.container.ContainerRequestContext;
import jakarta.ws.rs.container.ContainerResponseContext;
import jakarta.ws.rs.container.ContainerResponseFilter;
import jakarta.ws.rs.ext.Provider;

/**
 * <b>Class</b>: TotalRegistrosFilter<br/>
 * <b>Description</b>: Agrega {@code X-Total-Count} con el total que anoto el resource. Su
 *     prioridad es mayor que la del filtro de paginacion de Web API, asi que corre antes que el
 *     (los filtros de respuesta corren de mayor a menor prioridad).<br/>
 * <b>Copyright</b>: &copy; 2026 Luis Gustavo Cueva Basso. Licencia Apache 2.0 --
 *     ver LICENSE.txt en la raiz del proyecto.<br/>
 * <b>Company</b>: QuarkMan Platform<br/>
 */
@Provider
@SuppressWarnings("PMD.LawOfDemeter") // el filtro trabaja sobre el contexto que le da JAX-RS
@Priority(Priorities.USER + 1000)
public class TotalRegistrosFilter implements ContainerResponseFilter {

  static final String X_TOTAL_COUNT = "X-Total-Count";

  private final TotalRegistros totalRegistros;

  /**
   * Crea el filtro.
   *
   * @param totalRegistros total anotado en la peticion
   */
  @Inject
  public TotalRegistrosFilter(TotalRegistros totalRegistros) {
    this.totalRegistros = totalRegistros;
  }

  @Override
  public void filter(ContainerRequestContext request, ContainerResponseContext response) {
    Long total = totalRegistros.valor();
    if (total != null && !response.getHeaders().containsKey(X_TOTAL_COUNT)) {
      response.getHeaders().putSingle(X_TOTAL_COUNT, total);
    }
  }
}
