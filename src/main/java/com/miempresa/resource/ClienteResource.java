package com.miempresa.resource;

import com.miempresa.contract.api.ClientesApi;
import com.miempresa.contract.model.ClienteRequest;
import com.miempresa.contract.model.ClienteResponse;
import com.miempresa.contract.model.EstadisticasResponse;
import com.miempresa.mapper.ClienteMapper;
import com.miempresa.service.ClienteService;
import com.miempresa.web.TotalRegistros;
import dev.quarkman.web.filter.QuarkManWebNoEtag;
import jakarta.inject.Inject;
import jakarta.ws.rs.NotFoundException;
import java.util.List;
import java.util.UUID;
import org.jboss.logging.Logger;

/**
 * <b>Class</b>: ClienteResource<br/>
 * <b>Description</b>: Implementa la interfaz generada desde openapi/openapi.yaml. No cifra ni
 *     ofusca: recibe numeroDocumento, correo y telefono ya descifrados y quarkman-security-api los
 *     protege al escribir la respuesta. Las operaciones que devuelven un campo cifrado no llevan
 *     ETag, porque el texto cifrado cambia en cada respuesta.<br/>
 * <b>Copyright</b>: &copy; 2026 Luis Gustavo Cueva Basso. Licencia Apache 2.0 --
 *     ver LICENSE.txt en la raiz del proyecto.<br/>
 * <b>Company</b>: QuarkMan Platform<br/>
 */
public class ClienteResource implements ClientesApi {

  private static final Logger LOG = Logger.getLogger(ClienteResource.class); // org.jboss.logging

  private final ClienteService service;
  private final ClienteMapper mapper;
  private final TotalRegistros totalRegistros;

  /**
   * Crea el resource con sus dependencias.
   *
   * @param service logica de negocio
   * @param mapper conversion entre contrato y dto
   * @param totalRegistros total del listado para X-Total-Count
   */
  @Inject
  public ClienteResource(ClienteService service, ClienteMapper mapper,
      TotalRegistros totalRegistros) {
    this.service = service;
    this.mapper = mapper;
    this.totalRegistros = totalRegistros;
  }

  @Override
  @QuarkManWebNoEtag
  public List<ClienteResponse> listarClientes(Integer limit, Integer offset) {
    LOG.info("Listando clientes");
    totalRegistros.anotar(service.contar());
    return service.listar(offset, limit).stream().map(mapper::toResponse).toList();
  }

  @Override
  @QuarkManWebNoEtag
  public List<ClienteResponse> listarClientesPorPagina(Integer page, Integer size) {
    LOG.info("Listando clientes por pagina");
    totalRegistros.anotar(service.contar());
    return service.listar(page * size, size).stream().map(mapper::toResponse).toList();
  }

  @Override
  public ClienteResponse crearCliente(ClienteRequest clienteRequest, String idempotencyKey) {
    return mapper.toResponse(service.crear(mapper.toDto(clienteRequest)));
  }

  @Override
  @QuarkManWebNoEtag
  public ClienteResponse obtenerCliente(UUID clienteId) {
    return service.obtener(clienteId.toString())
        .map(mapper::toResponse)
        .orElseThrow(() -> noEncontrado(clienteId));
  }

  @Override
  public ClienteResponse actualizarCliente(UUID clienteId, ClienteRequest clienteRequest) {
    return service.actualizar(clienteId.toString(), mapper.toDto(clienteRequest))
        .map(mapper::toResponse)
        .orElseThrow(() -> noEncontrado(clienteId));
  }

  @Override
  public void eliminarCliente(UUID clienteId) {
    if (!service.eliminar(clienteId.toString())) {
      throw noEncontrado(clienteId);
    }
  }

  @Override
  @QuarkManWebNoEtag
  public EstadisticasResponse obtenerEstadisticas() {
    EstadisticasResponse respuesta = new EstadisticasResponse();
    respuesta.setTotal(service.contar());
    return respuesta;
  }

  private static NotFoundException noEncontrado(UUID clienteId) {
    return new NotFoundException("Cliente no encontrado: " + clienteId);
  }
}
