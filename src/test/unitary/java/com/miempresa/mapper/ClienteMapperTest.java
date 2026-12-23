package com.miempresa.mapper;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import com.miempresa.contract.model.ClienteCorreosRequest;
import com.miempresa.contract.model.ClienteCorreosResponse;
import com.miempresa.contract.model.ClienteRequest;
import com.miempresa.contract.model.ClienteResponse;
import com.miempresa.dto.ClienteDto;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.Test;

/**
 * <b>Class</b>: ClienteMapperTest<br/>
 * <b>Description</b>: Prueba el mapper que genera MapStruct ({@link ClienteMapperImpl}).<br/>
 * <b>Copyright</b>: &copy; 2026 Luis Gustavo Cueva Basso. Licencia Apache 2.0 --
 *     ver LICENSE.txt en la raiz del proyecto.<br/>
 * <b>Company</b>: QuarkMan Platform<br/>
 */
class ClienteMapperTest {

  private final ClienteMapper mapper = new ClienteMapperImpl();

  @Test
  void convierteRequestEnDto() {
    ClienteDto dto = mapper.toDto(new ClienteRequest()
        .tipoDocumento(ClienteRequest.TipoDocumentoEnum.DNI)
        .numeroDocumento("ABC123")
        .nombres("Ana")
        .apellidos("Torres")
        .fechaNacimiento("1990-05-17")
        .genero(ClienteRequest.GeneroEnum.FEMENINO)
        .correos(List.of(new ClienteCorreosRequest()
            .tipo(ClienteCorreosRequest.TipoEnum.PERSONAL)
            .correo("ana.torres@miempresa.com")
            .principal(true))));

    assertNull(dto.getId());
    assertEquals("DNI", dto.getTipoDocumento());
    assertEquals("FEMENINO", dto.getGenero());
    assertEquals("Torres", dto.getApellidos());
    assertEquals("ana.torres@miempresa.com", dto.getCorreos().get(0).getCorreo());
  }

  @Test
  void convierteDtoEnResponse() {
    String id = UUID.randomUUID().toString();
    ClienteResponse response = mapper.toResponse(ClienteDto.builder()
        .id(id)
        .tipoDocumento("RUC")
        .numeroDocumento("ABC123")
        .nombres("Ana")
        .apellidos("Torres")
        .estadoCivil("CASADO")
        .correos(List.of(new ClienteCorreosResponse().correo("ana.torres@miempresa.com")))
        .build());

    assertEquals(id, response.getId());
    assertEquals(ClienteResponse.TipoDocumentoEnum.RUC, response.getTipoDocumento());
    assertEquals(ClienteResponse.EstadoCivilEnum.CASADO, response.getEstadoCivil());
    assertEquals("ana.torres@miempresa.com", response.getCorreos().get(0).getCorreo());
  }

  @Test
  void losEnumsNulosQuedanNulos() {
    assertNull(mapper.toResponse(ClienteDto.builder().build()).getGenero());
    assertNull(mapper.toDto(new ClienteRequest()).getGenero());
  }
}
