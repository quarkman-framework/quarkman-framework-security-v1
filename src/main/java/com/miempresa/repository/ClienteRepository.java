package com.miempresa.repository;

import com.miempresa.dto.ClienteDto;
import java.util.List;
import java.util.Optional;

/**
 * <b>Class</b>: ClienteRepository<br/>
 * <b>Description</b>: Donde se guardan los registros de Cliente. El service solo conoce esta
 *     interfaz: para usar otro almacen (una base de datos, por ejemplo) se escribe otra
 *     implementacion y no cambia ni el service ni el resource.<br/>
 * <b>Copyright</b>: &copy; 2026 Luis Gustavo Cueva Basso. Licencia Apache 2.0 --
 *     ver LICENSE.txt en la raiz del proyecto.<br/>
 * <b>Company</b>: QuarkMan Platform<br/>
 */
public interface ClienteRepository {

  /** Una pagina de registros, en orden de registro. */
  List<ClienteDto> list(int limit, int offset);

  /** Cantidad de registros guardados. */
  long count();

  /** El registro con ese id, o vacio si no existe. */
  Optional<ClienteDto> findById(String id);

  /** Guarda el registro nuevo, le asigna el id y lo devuelve. */
  ClienteDto create(ClienteDto nuevo);

  /** Guarda los cambios de un registro que ya existe. */
  ClienteDto save(ClienteDto registro);

  /** Elimina el registro; false si no existia. */
  boolean delete(String id);
}
