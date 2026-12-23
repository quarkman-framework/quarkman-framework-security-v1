package com.miempresa.web;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import jakarta.ws.rs.container.ContainerRequestContext;
import jakarta.ws.rs.container.ContainerResponseContext;
import jakarta.ws.rs.core.MultivaluedHashMap;
import jakarta.ws.rs.core.MultivaluedMap;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * <b>Class</b>: TotalRegistrosFilterTest<br/>
 * <b>Description</b>: Prueba unitaria del filtro que envia X-Total-Count.<br/>
 * <b>Copyright</b>: &copy; 2026 Luis Gustavo Cueva Basso. Licencia Apache 2.0 --
 *     ver LICENSE.txt en la raiz del proyecto.<br/>
 * <b>Company</b>: QuarkMan Platform<br/>
 */
class TotalRegistrosFilterTest {

  private TotalRegistros totalRegistros;
  private TotalRegistrosFilter filter;
  private ContainerResponseContext response;
  private MultivaluedMap<String, Object> headers;

  @BeforeEach
  void setUp() {
    totalRegistros = new TotalRegistros();
    filter = new TotalRegistrosFilter(totalRegistros);
    response = mock(ContainerResponseContext.class);
    headers = new MultivaluedHashMap<>();
    when(response.getHeaders()).thenReturn(headers);
  }

  @Test
  @DisplayName("agrega X-Total-Count cuando el resource anoto el total")
  void agregaTotal() {
    totalRegistros.anotar(42);

    filter.filter(mock(ContainerRequestContext.class), response);

    assertEquals(42L, headers.getFirst(TotalRegistrosFilter.X_TOTAL_COUNT));
  }

  @Test
  @DisplayName("no agrega nada si el resource no anoto el total")
  void sinTotal() {
    filter.filter(mock(ContainerRequestContext.class), response);

    assertFalse(headers.containsKey(TotalRegistrosFilter.X_TOTAL_COUNT));
  }

  @Test
  @DisplayName("respeta un X-Total-Count que ya venga en la respuesta")
  void respetaExistente() {
    totalRegistros.anotar(42);
    headers.putSingle(TotalRegistrosFilter.X_TOTAL_COUNT, 7L);

    filter.filter(mock(ContainerRequestContext.class), response);

    assertEquals(7L, headers.getFirst(TotalRegistrosFilter.X_TOTAL_COUNT));
  }
}
