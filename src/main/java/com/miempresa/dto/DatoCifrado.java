package com.miempresa.dto;

import dev.quarkman.security.annotation.QuarkManEncrypted;

/**
 * <b>Class</b>: DatoCifrado<br/>
 * <b>Description</b>: Una propiedad cifrada marcada en Java, sin contrato. El valor cifrado queda
 *     ligado a {@code DatoCifrado.dato}.<br/>
 * <b>Copyright</b>: &copy; 2026 Luis Gustavo Cueva Basso. Licencia Apache 2.0 --
 *     ver LICENSE.txt en la raiz del proyecto.<br/>
 * <b>Company</b>: QuarkMan Platform<br/>
 */
public record DatoCifrado(@QuarkManEncrypted String dato) {
}
