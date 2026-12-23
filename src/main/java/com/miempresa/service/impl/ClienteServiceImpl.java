package com.miempresa.service.impl;

import com.miempresa.dto.ClienteDto;
import com.miempresa.repository.ClienteRepository;
import com.miempresa.service.ClienteService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import java.util.List;
import java.util.Optional;

/**
 * <b>Class</b>: ClienteServiceImpl<br/>
 * <b>Description</b>: Logica de negocio de clientes; guarda y lee a traves de
 *     {@link ClienteRepository}.<br/>
 * <b>Copyright</b>: &copy; 2026 Luis Gustavo Cueva Basso. Licencia Apache 2.0 --
 *     ver LICENSE.txt en la raiz del proyecto.<br/>
 * <b>Company</b>: QuarkMan Platform<br/>
 */
@ApplicationScoped
public class ClienteServiceImpl implements ClienteService {

  private final ClienteRepository repository;

  /**
   * Crea el service con su repositorio.
   *
   * @param repository donde se guardan los clientes
   */
  @Inject
  public ClienteServiceImpl(ClienteRepository repository) {
    this.repository = repository;
  }

  @Override
  public List<ClienteDto> listar(int offset, int limit) {
    return repository.list(limit, offset);
  }

  @Override
  public long contar() {
    return repository.count();
  }

  @Override
  public Optional<ClienteDto> obtener(String id) {
    return repository.findById(id);
  }

  @Override
  public ClienteDto crear(ClienteDto cliente) {
    return repository.create(cliente);
  }

  @Override
  public Optional<ClienteDto> actualizar(String id, ClienteDto cliente) {
    return repository.findById(id)
        .map(actual -> repository.save(cliente.toBuilder().id(id).build()));
  }

  @Override
  public boolean eliminar(String id) {
    return repository.delete(id);
  }
}
