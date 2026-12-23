package com.miempresa.mapper;

import com.miempresa.contract.model.ClienteRequest;
import com.miempresa.contract.model.ClienteResponse;
import com.miempresa.dto.ClienteDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

/**
 * <b>Class</b>: ClienteMapper<br/>
 * <b>Description</b>: Convierte entre los modelos generados del contrato y {@link ClienteDto}.
 *     MapStruct genera {@code ClienteMapperImpl} al compilar y escribe la conversion de cada
 *     propiedad; a mano solo estan los enums, que el dto guarda como texto.<br/>
 * <b>Copyright</b>: &copy; 2026 Luis Gustavo Cueva Basso. Licencia Apache 2.0 --
 *     ver LICENSE.txt en la raiz del proyecto.<br/>
 * <b>Company</b>: QuarkMan Platform<br/>
 */
@Mapper(componentModel = MappingConstants.ComponentModel.JAKARTA_CDI,
    unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ClienteMapper {

  /**
   * Convierte el request del contrato en el dto interno.
   *
   * @param request datos recibidos
   * @return dto sin id
   */
  @Mapping(target = "id", ignore = true)
  ClienteDto toDto(ClienteRequest request);

  /**
   * Convierte el dto interno en el response del contrato.
   *
   * @param dto datos internos
   * @return response del contrato
   */
  ClienteResponse toResponse(ClienteDto dto);

  /** Enum de la respuesta a partir del texto que guarda el dto. */
  default ClienteResponse.TipoDocumentoEnum toTipoDocumentoEnum(String value) {
    return value == null ? null : ClienteResponse.TipoDocumentoEnum.fromValue(value);
  }

  /** Enum de la respuesta a partir del texto que guarda el dto. */
  default ClienteResponse.GeneroEnum toGeneroEnum(String value) {
    return value == null ? null : ClienteResponse.GeneroEnum.fromValue(value);
  }

  /** Enum de la respuesta a partir del texto que guarda el dto. */
  default ClienteResponse.EstadoCivilEnum toEstadoCivilEnum(String value) {
    return value == null ? null : ClienteResponse.EstadoCivilEnum.fromValue(value);
  }

  /** Texto que guarda el dto a partir del enum de la peticion. */
  default String toText(ClienteRequest.TipoDocumentoEnum enumValue) {
    return enumValue == null ? null : enumValue.value();
  }

  /** Texto que guarda el dto a partir del enum de la peticion. */
  default String toText(ClienteRequest.GeneroEnum enumValue) {
    return enumValue == null ? null : enumValue.value();
  }

  /** Texto que guarda el dto a partir del enum de la peticion. */
  default String toText(ClienteRequest.EstadoCivilEnum enumValue) {
    return enumValue == null ? null : enumValue.value();
  }
}
