package com.miempresa.repository.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.miempresa.dto.ClienteDto;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * <b>Class</b>: ClienteRepositoryImplTest<br/>
 * <b>Description</b>: Prueba unitaria sin Quarkus del almacen en memoria (carpeta
 *     src/test/unitary, Surefire).<br/>
 * <b>Copyright</b>: &copy; 2026 Luis Gustavo Cueva Basso. Licencia Apache 2.0 --
 *     ver LICENSE.txt en la raiz del proyecto.<br/>
 * <b>Company</b>: QuarkMan Platform<br/>
 */
class ClienteRepositoryImplTest {

  private static final String ID_PRIMERO =
      ClienteRepositoryImpl.PREFIJO_ID_EJEMPLO + "000000000001";

  private ClienteRepositoryImpl repositorio;

  @BeforeEach
  void setUp() {
    repositorio = new ClienteRepositoryImpl();
    repositorio.loadSampleData();
  }

  @Test
  @DisplayName("Seeds 50 records, in registration order")
  void loadSampleData_seedsFiftyRecordsInOrder() {
    List<ClienteDto> todos = repositorio.list(100, 0);

    assertEquals(50, todos.size());
    assertEquals(50, repositorio.count());
    assertEquals(ID_PRIMERO, todos.get(0).getId());
    assertEquals("Ana", todos.get(0).getNombres());
  }

  @Test
  @DisplayName("Each sample record has its nested lists")
  void sample_hasDireccionesTelefonosAndCorreos() {
    ClienteDto primero = repositorio.findById(ID_PRIMERO).orElseThrow();

    assertFalse(primero.getDirecciones().isEmpty());
    assertFalse(primero.getTelefonos().isEmpty());
    assertFalse(primero.getCorreos().isEmpty());
  }

  @Test
  @DisplayName("Pages from offset with limit")
  void list_respectsOffsetAndLimit() {
    assertEquals(3, repositorio.list(3, 10).size());
    assertEquals(ID_PRIMERO, repositorio.list(1, 0).get(0).getId());
    assertTrue(repositorio.list(10, 60).isEmpty());
  }

  @Test
  @DisplayName("Returns empty for an unknown id")
  void findById_withUnknownId_returnsEmpty() {
    assertTrue(repositorio.findById("00000000-0000-0000-0000-000000000000").isEmpty());
  }

  @Test
  @DisplayName("Assigns a new id and stores the record on create")
  void create_assignsANewIdAndStoresTheRecord() {
    ClienteDto creado = repositorio.create(ClienteDto.builder().nombres("Eva").build());

    assertNotNull(creado.getId());
    assertEquals(51, repositorio.count());
    assertEquals(creado.getId(), repositorio.list(1, 50).get(0).getId());
    assertTrue(repositorio.findById(creado.getId()).isPresent());
  }

  @Test
  @DisplayName("Returns the saved record")
  void save_returnsTheSavedRecord() {
    ClienteDto existente = repositorio.findById(ID_PRIMERO).orElseThrow();

    ClienteDto guardado = repositorio.save(existente.toBuilder().nombres("Eva").build());

    assertEquals("Eva", repositorio.findById(ID_PRIMERO).orElseThrow().getNombres());
    assertEquals(ID_PRIMERO, guardado.getId());
  }

  @Test
  @DisplayName("Removes the record and returns false if it did not exist")
  void delete_removesTheRecordAndReturnsFalseIfMissing() {
    assertTrue(repositorio.delete(ID_PRIMERO));
    assertTrue(repositorio.findById(ID_PRIMERO).isEmpty());
    assertEquals(49, repositorio.count());
    assertFalse(repositorio.delete(ID_PRIMERO));
  }
}
