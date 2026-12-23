package com.miempresa.automated;

import dev.quarkman.security.crypto.QuarkManJweCipher;
import dev.quarkman.security.key.QuarkManKeyRing;
import dev.quarkman.security.key.QuarkManSecurityDevKey;
import java.util.Arrays;
import java.util.Base64;
import java.util.Map;
import javax.crypto.spec.SecretKeySpec;
import org.jose4j.jwe.JsonWebEncryption;
import org.jose4j.lang.JoseException;

/**
 * <b>Class</b>: ValoresCifrados<br/>
 * <b>Description</b>: Arma, para las pruebas, valores cifrados que la API debe aceptar o
 *     rechazar.<br/>
 * <b>Copyright</b>: &copy; 2026 Luis Gustavo Cueva Basso. Licencia Apache 2.0 --
 *     ver LICENSE.txt en la raiz del proyecto.<br/>
 * <b>Company</b>: QuarkMan Platform<br/>
 */
public final class ValoresCifrados {

  /** Segunda clave de pruebas (32 bytes), en Base64. */
  public static final String CLAVE_K2 = Base64.getEncoder().encodeToString(clave((byte) 7));


  private ValoresCifrados() {
  }

  private static byte[] clave(byte relleno) {
    byte[] bytes = new byte[32];
    Arrays.fill(bytes, relleno);
    return bytes;
  }

  /** Cifra con la segunda clave y su kid (k2). */
  public static String conClaveK2(String destino, String valor) {
    return cifrador("k2", clave((byte) 7)).encrypt(destino, valor);
  }

  /** Descifra con la segunda clave. */
  public static String descifrarK2(String destino, String valor) {
    return cifrador("k2", clave((byte) 7)).decrypt(destino, valor);
  }

  /** Cifra con otra clave, pero dice que es k1. */
  public static String conOtraClave(String destino, String valor) {
    return cifrador("k1", clave((byte) 9)).encrypt(destino, valor);
  }

  /** Cifra con la clave de pruebas y A128CBC-HS256, un algoritmo que el SDK no acepta. */
  public static String conOtroAlgoritmo(String destino, String valor) throws JoseException {
    return jwe(destino, valor, "A128CBC-HS256", false);
  }

  /** Cifra con la clave de pruebas y el valor comprimido (cabecera zip). */
  public static String comprimido(String destino, String valor) throws JoseException {
    return jwe(destino, valor, "A256GCM", true);
  }

  /** Cambia un caracter del texto cifrado, la cuarta parte del JWE. */
  public static String alterado(String token) {
    String[] partes = token.split("\\.", -1);
    char primero = partes[3].charAt(0);
    partes[3] = (primero == 'A' ? 'B' : 'A') + partes[3].substring(1);
    return String.join(".", partes);
  }

  private static QuarkManJweCipher cifrador(String kid, byte[] bytes) {
    return new QuarkManJweCipher(QuarkManKeyRing.of(kid, Map.of(kid, bytes)), 0);
  }

  private static String jwe(String destino, String valor, String algoritmo, boolean zip)
      throws JoseException {
    JsonWebEncryption jwe = new JsonWebEncryption();
    jwe.setAlgorithmHeaderValue("dir");
    jwe.setEncryptionMethodHeaderParameter(algoritmo);
    jwe.setKey(new SecretKeySpec(QuarkManSecurityDevKey.bytes(), "AES"));
    jwe.setKeyIdHeaderValue(QuarkManSecurityDevKey.KID);
    jwe.setHeader("qm", destino);
    if (zip) {
      jwe.enableDefaultCompression();
    }
    jwe.setPlaintext(valor);
    return jwe.getCompactSerialization();
  }
}
