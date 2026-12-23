package com.miempresa.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.miempresa.dto.ClienteDto;
import com.miempresa.repository.impl.ClienteRepositoryImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * <b>Class</b>: ClienteServiceImplTest<br/>
 * <b>Description</b>: Prueba unitaria sin Quarkus (carpeta src/test/unitary, Surefire).<br/>
 * <b>Copyright</b>: &copy; 2026 Luis Gustavo Cueva Basso. Licencia Apache 2.0 --
 *     ver LICENSE.txt en la raiz del proyecto.<br/>
 * <b>Company</b>: QuarkMan Platform<br/>
 */
class ClienteServiceImplTest {

  private ClienteServiceImpl service;

  @BeforeEach
  void setUp() {
    service = new ClienteServiceImpl(new ClienteRepositoryImpl());
  }

  private ClienteDto cliente(String nombres) {
    return ClienteDto.builder()
        .nombres(nombres).apellidos("Torres").build();
  }

  @Test
  @DisplayName("crear asigna un id y el cliente se puede obtener")
  void crearYObtener() {
    ClienteDto creado = service.crear(cliente("Ana"));

    assertNotNull(creado.getId());
    assertEquals("Ana", service.obtener(creado.getId()).orElseThrow().getNombres());
    assertEquals(1, service.contar());
  }

  @Test
  @DisplayName("listar respeta offset, limit y el orden de registro")
  void listarPaginado() {
    service.crear(cliente("Uno"));
    service.crear(cliente("Dos"));
    service.crear(cliente("Tres"));

    assertEquals("Dos", service.listar(1, 1).get(0).getNombres());
    assertEquals(2, service.listar(1, 10).size());
    assertTrue(service.listar(5, 10).isEmpty());
  }

  @Test
  @DisplayName("actualizar reemplaza los datos y conserva el id")
  void actualizar() {
    ClienteDto creado = service.crear(cliente("Ana"));

    ClienteDto actualizado = service.actualizar(creado.getId(), cliente("Eva")).orElseThrow();

    assertEquals(creado.getId(), actualizado.getId());
    assertEquals("Eva", service.obtener(creado.getId()).orElseThrow().getNombres());
    assertTrue(service.actualizar("no-existe", cliente("Eva")).isEmpty());
  }

  @Test
  @DisplayName("eliminar quita el cliente y devuelve false si no existe")
  void eliminar() {
    ClienteDto creado = service.crear(cliente("Ana"));

    assertTrue(service.eliminar(creado.getId()));
    assertFalse(service.eliminar(creado.getId()));
    assertEquals(0, service.contar());
  }

  @Test
  @DisplayName("obtener un id que no existe devuelve vacio")
  void obtenerInexistente() {
    assertTrue(service.obtener("no-existe").isEmpty());
  }
}
