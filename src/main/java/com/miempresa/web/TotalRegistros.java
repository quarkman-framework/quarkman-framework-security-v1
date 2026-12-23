package com.miempresa.web;

import jakarta.enterprise.context.RequestScoped;

/**
 * <b>Class</b>: TotalRegistros<br/>
 * <b>Description</b>: Guarda, durante una peticion, el total de registros de un listado. El
 *     resource lo anota y {@link TotalRegistrosFilter} lo envia como {@code X-Total-Count}, que
 *     es lo que necesita Web API para armar la cabecera {@code Link}. Hace falta porque la
 *     interfaz generada devuelve una lista y no un {@code Response}.<br/>
 * <b>Copyright</b>: &copy; 2026 Luis Gustavo Cueva Basso. Licencia Apache 2.0 --
 *     ver LICENSE.txt en la raiz del proyecto.<br/>
 * <b>Company</b>: QuarkMan Platform<br/>
 */
@RequestScoped
public class TotalRegistros {

  private Long total;

  /**
   * Anota el total de registros.
   *
   * @param total total de registros
   */
  public void anotar(long total) {
    this.total = total;
  }

  /**
   * Devuelve el total anotado.
   *
   * @return total, o null si el resource no lo anoto
   */
  public Long valor() {
    return total;
  }
}
