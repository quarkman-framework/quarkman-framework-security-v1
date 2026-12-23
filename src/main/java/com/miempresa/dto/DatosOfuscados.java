package com.miempresa.dto;

import dev.quarkman.security.annotation.QuarkManMaskStyle;
import dev.quarkman.security.annotation.QuarkManMasked;

/**
 * <b>Class</b>: DatosOfuscados<br/>
 * <b>Description</b>: El mismo valor con cada estilo de ofuscado, marcado en Java sin
 *     contrato.<br/>
 * <b>Copyright</b>: &copy; 2026 Luis Gustavo Cueva Basso. Licencia Apache 2.0 --
 *     ver LICENSE.txt en la raiz del proyecto.<br/>
 * <b>Company</b>: QuarkMan Platform<br/>
 */
public record DatosOfuscados(
    @QuarkManMasked String porDefecto,
    @QuarkManMasked(style = QuarkManMaskStyle.FULL) String completo,
    @QuarkManMasked(style = QuarkManMaskStyle.EMAIL) String correo,
    @QuarkManMasked(style = QuarkManMaskStyle.CARD) String tarjeta,
    @QuarkManMasked(style = QuarkManMaskStyle.NAME) String nombre) {

  /**
   * Repite el valor en todos los estilos.
   *
   * @param valor valor en claro
   * @return el valor, una vez por estilo
   */
  public static DatosOfuscados de(String valor) {
    return new DatosOfuscados(valor, valor, valor, valor, valor);
  }
}
