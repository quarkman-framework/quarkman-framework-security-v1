package com.miempresa.dto;

import com.miempresa.contract.model.ClienteCorreosResponse;
import com.miempresa.contract.model.ClienteDireccionesResponse;
import com.miempresa.contract.model.ClienteTelefonosResponse;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

/**
 * <b>Class</b>: ClienteDto<br/>
 * <b>Description</b>: Datos internos de Cliente; no es una entidad de base de datos. El service
 *     y el repositorio no ven las clases request y response generadas del contrato (salvo las
 *     de objetos anidados); el mapper convierte en el borde. Los enums se guardan como texto.
 *     Lombok escribe al compilar los getters, los setters, equals, hashCode, toString, los
 *     constructores y el builder (los objetos se construyen con el builder); copiar los campos
 *     en un PUT o un PATCH lo hace el mapper, asi que agregar una propiedad es agregar solo su
 *     campo.<br/>
 * <b>Copyright</b>: &copy; 2026 Luis Gustavo Cueva Basso. Licencia Apache 2.0 --
 *     ver LICENSE.txt en la raiz del proyecto.<br/>
 * <b>Company</b>: QuarkMan Platform<br/>
 */
@Data
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor
public class ClienteDto {

  private String id;
  private String tipoDocumento;
  /** Dato sensible: no aparece en toString, asi que no llega al log. */
  @ToString.Exclude
  private String numeroDocumento;
  private String nombres;
  private String apellidos;
  private String fechaNacimiento;
  private String genero;
  private String estadoCivil;
  private String nacionalidad;
  private String ocupacion;
  private List<ClienteDireccionesResponse> direcciones;
  private List<ClienteTelefonosResponse> telefonos;
  private List<ClienteCorreosResponse> correos;
}
