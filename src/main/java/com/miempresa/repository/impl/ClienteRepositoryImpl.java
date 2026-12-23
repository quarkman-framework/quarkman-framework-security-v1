package com.miempresa.repository.impl;

import com.miempresa.contract.model.ClienteCorreosResponse;
import com.miempresa.contract.model.ClienteDireccionesResponse;
import com.miempresa.contract.model.ClienteTelefonosResponse;
import com.miempresa.dto.ClienteDto;
import com.miempresa.repository.ClienteRepository;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * <b>Class</b>: ClienteRepositoryImpl<br/>
 * <b>Description</b>: Almacen en memoria de Cliente, en orden de registro: suficiente para
 *     probar los SDK sin base de datos. Al arrancar siembra 50 registros de ejemplo, cada uno
 *     con nombre y apellidos distintos, para probar la paginacion sin crear nada antes. Para
 *     usar otro almacen se escribe otra implementacion de {@link ClienteRepository} y se borra
 *     esta clase: el service y el resource no cambian.<br/>
 * <b>Copyright</b>: &copy; 2026 Luis Gustavo Cueva Basso. Licencia Apache 2.0 --
 *     ver LICENSE.txt en la raiz del proyecto.<br/>
 * <b>Company</b>: QuarkMan Platform<br/>
 */
@ApplicationScoped
@SuppressWarnings({
    "PMD.AvoidDuplicateLiterals",
    "PMD.TooManyMethods"})
public class ClienteRepositoryImpl implements ClienteRepository {

  /** Prefijo de los ids de ejemplo; los 12 ultimos digitos son el numero del registro. */
  public static final String PREFIJO_ID_EJEMPLO = "a1b2c3d4-0000-4000-8000-";

  private static final int EJEMPLOS = 50;

  /** Nombres y apellidos de los registros de ejemplo, separados por «|». */
  private static final List<String> NOMBRES_EJEMPLO = List.of(
      "Ana|Torres Quispe",
      "Luis|Ramírez Flores",
      "Carmen|Rojas Huamán",
      "Jorge|Mendoza Castillo",
      "Rosa|Vargas Chávez",
      "Carlos|Gutiérrez Salazar",
      "Lucía|Paredes Romero",
      "Miguel|Herrera Navarro",
      "Sofía|Castro Medina",
      "Diego|Morales Ríos",
      "Valeria|Ortiz Cárdenas",
      "Andrés|Silva Espinoza",
      "Gabriela|Reyes Aguilar",
      "Fernando|Cruz Valdivia",
      "Patricia|Delgado Ponce",
      "Ricardo|Soto Villanueva",
      "Daniela|Ramos Cabrera",
      "Javier|Vega Campos",
      "Mariana|León Guerrero",
      "Raúl|Fernández Palacios",
      "Isabel|Díaz Zapata",
      "Héctor|Núñez Benavides",
      "Elena|Álvarez Pacheco",
      "Óscar|Molina Tapia",
      "Paola|Sánchez Rivera",
      "Martín|López Carrasco",
      "Claudia|Gómez Arias",
      "Eduardo|Pérez Montoya",
      "Natalia|Chávez Ibarra",
      "Sergio|Rivas Peralta",
      "Mónica|Cárdenas Luna",
      "Pablo|Figueroa Mejía",
      "Teresa|Bravo Salinas",
      "Alberto|Acosta Fuentes",
      "Verónica|Córdova Miranda",
      "Gustavo|Peña Escobar",
      "Liliana|Rosales Vera",
      "Manuel|Contreras Ayala",
      "Silvia|Rengifo Marín",
      "Víctor|Gálvez Ochoa",
      "Adriana|Zevallos Lozano",
      "Ernesto|Huerta Cueva",
      "Beatriz|Cabello Robles",
      "Alejandro|Olivares Sosa",
      "Diana|Linares Solís",
      "Roberto|Barrios Cornejo",
      "Jimena|Gallardo Moreno",
      "Felipe|Pineda Ugarte",
      "Lorena|Bustamante Neyra",
      "Tomás|Arce Saavedra");

  private final Map<String, ClienteDto> registros = new ConcurrentHashMap<>();
  private final List<String> orden = new ArrayList<>();

  /** Siembra los registros de ejemplo con ids fijos: se prueba sin crear nada antes. */
  @PostConstruct
  public void loadSampleData() {
    synchronized (orden) {
      for (int n = 1; n <= EJEMPLOS; n++) {
        ClienteDto item = sample(n);
        registros.put(item.getId(), item);
        orden.add(item.getId());
      }
    }
  }

  /** Registro de ejemplo numero {@code n}; el primero lleva el example del contrato. */
  private static ClienteDto sample(int n) {
    String[] persona = persona(n);
    return ClienteDto.builder()
        .id(PREFIJO_ID_EJEMPLO + String.format("%012d", n))
        .tipoDocumento(List.of("DNI", "PASAPORTE", "CARNET_EXTRANJERIA", "RUC").get((n - 1) % 4))
        .numeroDocumento("ABC" + String.format("%03d", 123L + n - 1))
        .nombres(persona[0])
        .apellidos(persona[1])
        .fechaNacimiento(LocalDate.parse("2026-10-12").plusDays(n - 1L).toString())
        .genero(List.of("MASCULINO", "FEMENINO", "OTRO").get((n - 1) % 3))
        .estadoCivil(List.of("SOLTERO", "CASADO", "CONVIVIENTE", "DIVORCIADO", "VIUDO")
            .get((n - 1) % 5))
        .nacionalidad("PE")
        .ocupacion("Texto de ejemplo" + (n == 1 ? "" : " " + n))
        .direcciones(ejemplosDeDirecciones(n))
        .telefonos(ejemplosDeTelefonos(n))
        .correos(ejemplosDeCorreos(n))
        .build();
  }

  /** Nombres y apellidos del registro de ejemplo número {@code n}. */
  private static String[] persona(int n) {
    return NOMBRES_EJEMPLO.get((n - 1) % NOMBRES_EJEMPLO.size()).split("\\|");
  }

  // CPD-OFF: los recursos que comparten un objeto anidado repiten estos ejemplos

  /** De 1 a 3 elementos de «direcciones» en el registro n. */
  private static List<ClienteDireccionesResponse> ejemplosDeDirecciones(int n) {
    List<ClienteDireccionesResponse> elementos = new ArrayList<>();
    int cantidad = 1 + (n - 1) % 3;
    for (int j = 0; j < cantidad; j++) {
      elementos.add(sampleClienteDireccionesResponse(((n - 1 + j) % EJEMPLOS) + 1, j == 0));
    }
    return elementos;
  }

  private static ClienteDireccionesResponse sampleClienteDireccionesResponse(int n,
      boolean primero) {
    ClienteDireccionesResponse dto = new ClienteDireccionesResponse();
    dto.setTipo(ClienteDireccionesResponse.TipoEnum.fromValue(List.of("CASA", "TRABAJO", "OTRO")
        .get((n - 1) % 3)));
    dto.setDireccion("Texto de ejemplo" + (n == 1 ? "" : " " + n));
    dto.setReferenciaDireccion("Texto de ejemplo" + (n == 1 ? "" : " " + n));
    dto.setCiudad("Texto de ejemplo" + (n == 1 ? "" : " " + n));
    dto.setRegion("Texto de ejemplo" + (n == 1 ? "" : " " + n));
    dto.setPais("PE");
    dto.setCodigoPostal("ABC123");
    dto.setPrincipal(primero);
    return dto;
  }

  /** De 1 a 3 elementos de «telefonos» en el registro n. */
  private static List<ClienteTelefonosResponse> ejemplosDeTelefonos(int n) {
    List<ClienteTelefonosResponse> elementos = new ArrayList<>();
    int cantidad = 1 + (n - 1) % 3;
    for (int j = 0; j < cantidad; j++) {
      elementos.add(sampleClienteTelefonosResponse(((n - 1 + j) % EJEMPLOS) + 1, j == 0));
    }
    return elementos;
  }

  private static ClienteTelefonosResponse sampleClienteTelefonosResponse(int n, boolean primero) {
    ClienteTelefonosResponse dto = new ClienteTelefonosResponse();
    dto.setTipo(ClienteTelefonosResponse.TipoEnum.fromValue(List.of("MOVIL", "CASA", "TRABAJO",
        "OTRO").get((n - 1) % 4)));
    dto.setTelefono("+51987654321");
    dto.setExtension("1234");
    dto.setPrincipal(primero);
    return dto;
  }

  /** De 1 a 3 elementos de «correos» en el registro n. */
  private static List<ClienteCorreosResponse> ejemplosDeCorreos(int n) {
    List<ClienteCorreosResponse> elementos = new ArrayList<>();
    int cantidad = 1 + (n - 1) % 3;
    for (int j = 0; j < cantidad; j++) {
      elementos.add(sampleClienteCorreosResponse(((n - 1 + j) % EJEMPLOS) + 1, j == 0));
    }
    return elementos;
  }

  private static ClienteCorreosResponse sampleClienteCorreosResponse(int n, boolean primero) {
    ClienteCorreosResponse dto = new ClienteCorreosResponse();
    dto.setTipo(ClienteCorreosResponse.TipoEnum.fromValue(List.of("PERSONAL", "TRABAJO", "OTRO")
        .get((n - 1) % 3)));
    dto.setCorreo("usuario" + (n == 1 ? "" : String.valueOf(n)) + "@ejemplo.com");
    dto.setPrincipal(primero);
    return dto;
  }

  // CPD-ON

  @Override
  public List<ClienteDto> list(int limit, int offset) {
    synchronized (orden) {
      return orden.stream().skip(offset).limit(limit).map(registros::get).toList();
    }
  }

  @Override
  public long count() {
    return registros.size();
  }

  @Override
  public Optional<ClienteDto> findById(String id) {
    return Optional.ofNullable(registros.get(id));
  }

  @Override
  public ClienteDto create(ClienteDto nuevo) {
    ClienteDto guardado = nuevo.toBuilder().id(UUID.randomUUID().toString()).build();
    synchronized (orden) {
      registros.put(guardado.getId(), guardado);
      orden.add(guardado.getId());
    }
    return guardado;
  }

  @Override
  public ClienteDto save(ClienteDto registro) {
    registros.put(registro.getId(), registro);
    return registro;
  }

  @Override
  public boolean delete(String id) {
    synchronized (orden) {
      orden.remove(id);
      return registros.remove(id) != null;
    }
  }
}
