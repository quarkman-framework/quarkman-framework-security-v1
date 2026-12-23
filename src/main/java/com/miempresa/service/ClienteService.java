package com.miempresa.service;

import com.miempresa.dto.ClienteDto;
import java.util.List;
import java.util.Optional;

/**
 * <b>Class</b>: ClienteService<br/>
 * <b>Description</b>: Logica de negocio de clientes.<br/>
 * <b>Copyright</b>: &copy; 2026 Luis Gustavo Cueva Basso. Licencia Apache 2.0 --
 *     ver LICENSE.txt en la raiz del proyecto.<br/>
 * <b>Company</b>: QuarkMan Platform<br/>
 */
public interface ClienteService {

  /**
   * Lista una pagina de clientes, ordenados por fecha de registro.
   *
   * @param offset posicion del primer cliente
   * @param limit cantidad maxima de clientes
   * @return clientes de la pagina
   */
  List<ClienteDto> listar(int offset, int limit);

  /**
   * Cuenta los clientes registrados.
   *
   * @return total de clientes
   */
  long contar();

  /**
   * Busca un cliente por su id.
   *
   * @param id id del cliente
   * @return el cliente, si existe
   */
  Optional<ClienteDto> obtener(String id);

  /**
   * Registra un cliente nuevo.
   *
   * @param cliente datos del cliente
   * @return el cliente con su id
   */
  ClienteDto crear(ClienteDto cliente);

  /**
   * Reemplaza los datos de un cliente.
   *
   * @param id id del cliente
   * @param cliente datos nuevos
   * @return el cliente actualizado, si existe
   */
  Optional<ClienteDto> actualizar(String id, ClienteDto cliente);

  /**
   * Elimina un cliente.
   *
   * @param id id del cliente
   * @return true si existia
   */
  boolean eliminar(String id);
}
