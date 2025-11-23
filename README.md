# Catálogo de Eventos y Venues - Arquitectura Hexagonal

Proyecto Spring Boot refactorizado hacia una **Arquitectura Hexagonal (Ports & Adapters)**, separando el núcleo de negocio de los frameworks externos para lograr independencia tecnológica, mayor mantenibilidad y facilidad de pruebas unitarias.

## Arquitectura

El proyecto sigue los principios de la Arquitectura Hexagonal, organizado por **agregados** (Evento y Venue) para una mejor separación de responsabilidades y escalabilidad.

### Estructura de Paquetes Mejorada

```
com.codeup.catalogo/
├── dominio/                          # Núcleo de negocio (sin dependencias externas)
│   ├── evento/                      # Agregado Evento
│   │   ├── modelo/                  # Entidades de dominio puras
│   │   │   └── Event.java
│   │   └── puerto/
│   │       ├── entrada/             # Puertos de entrada (casos de uso)
│   │       │   ├── CrearEventoUseCase.java
│   │       │   ├── ObtenerEventoUseCase.java
│   │       │   ├── ActualizarEventoUseCase.java
│   │       │   └── EliminarEventoUseCase.java
│   │       └── salida/               # Puertos de salida (repositorios)
│   │           └── EventRepositoryPort.java
│   ├── venue/                        # Agregado Venue
│   │   ├── modelo/
│   │   │   └── Venue.java
│   │   └── puerto/
│   │       ├── entrada/
│   │       │   ├── CrearVenueUseCase.java
│   │       │   ├── ObtenerVenueUseCase.java
│   │       │   ├── ActualizarVenueUseCase.java
│   │       │   └── EliminarVenueUseCase.java
│   │       └── salida/
│   │           └── VenueRepositoryPort.java
│   └── comun/                        # Elementos compartidos del dominio
│       └── excepcion/
│           └── DominioExcepcion.java
│
├── aplicacion/                       # Capa de aplicación
│   ├── evento/
│   │   └── usecase/                  # Implementaciones de casos de uso
│   │       ├── CrearEventoUseCaseImpl.java
│   │       ├── ObtenerEventoUseCaseImpl.java
│   │       ├── ActualizarEventoUseCaseImpl.java
│   │       └── EliminarEventoUseCaseImpl.java
│   └── venue/
│       └── usecase/
│           ├── CrearVenueUseCaseImpl.java
│           ├── ObtenerVenueUseCaseImpl.java
│           ├── ActualizarVenueUseCaseImpl.java
│           └── EliminarVenueUseCaseImpl.java
│
└── infraestructura/                  # Adaptadores y frameworks
    ├── adaptador/
    │   ├── entrada/
    │   │   └── rest/                 # Adaptadores REST (controladores)
    │   │       ├── EventRestAdapter.java
    │   │       ├── VenueRestAdapter.java
    │   │       └── HomeRestAdapter.java
    │   └── salida/
    │       └── persistencia/         # Adaptadores de persistencia
    │           ├── EventJpaAdapter.java
    │           └── VenueJpaAdapter.java
    ├── dto/                          # DTOs para transporte de datos
    │   ├── EventDTO.java
    │   └── VenueDTO.java
    ├── mapper/                       # Mappers MapStruct
    │   ├── EventMapper.java
    │   └── VenueMapper.java
    ├── persistencia/                  # Repositorios de persistencia
    │   ├── InMemoryEventRepository.java
    │   └── InMemoryVenueRepository.java
    ├── config/                       # Configuración de Spring
    │   └── UseCaseConfig.java
    └── excepcion/                    # Manejo de excepciones HTTP
        ├── GlobalExceptionHandler.java
        └── ErrorResponse.java
```

## Principios de la Arquitectura

### 1. Separación por Agregados
- **Evento**: Todo lo relacionado con eventos está agrupado en `dominio/evento/` y `aplicacion/evento/`
- **Venue**: Todo lo relacionado con venues está agrupado en `dominio/venue/` y `aplicacion/venue/`
- **Común**: Elementos compartidos como excepciones en `dominio/comun/`

### 2. Independencia del Dominio
- El dominio **NO** tiene dependencias de frameworks (Spring, JPA, etc.)
- Las entidades de dominio son POJOs puros
- Las excepciones de dominio son independientes

### 3. Puertos y Adaptadores
- **Puertos de Entrada**: Interfaces que definen los casos de uso (`dominio/*/puerto/entrada/`)
- **Puertos de Salida**: Interfaces que definen las dependencias (`dominio/*/puerto/salida/`)
- **Adaptadores de Entrada**: Implementaciones REST (`infraestructura/adaptador/entrada/rest/`)
- **Adaptadores de Salida**: Implementaciones de persistencia (`infraestructura/adaptador/salida/persistencia/`)

### 4. Mapeo con MapStruct
- Conversión automática entre modelos de dominio y DTOs
- Separación clara entre la representación interna (dominio) y externa (DTOs)

## Tecnologías Utilizadas

- **Spring Boot 3.5.7**: Framework de aplicación
- **MapStruct 1.5.5**: Mapeo entre objetos
- **SpringDoc OpenAPI 2.7.0**: Documentación de API (Swagger)
- **Java 17**: Lenguaje de programación
- **Maven**: Gestión de dependencias

## Endpoints de la API

### Eventos
- `POST /events` - Crear un evento
- `GET /events` - Listar todos los eventos
- `GET /events/{id}` - Obtener un evento por ID
- `PUT /events/{id}` - Actualizar un evento
- `DELETE /events/{id}` - Eliminar un evento

### Venues
- `POST /venues` - Crear un venue
- `GET /venues` - Listar todos los venues
- `GET /venues/{id}` - Obtener un venue por ID
- `PUT /venues/{id}` - Actualizar un venue
- `DELETE /venues/{id}` - Eliminar un venue

## Documentación Swagger

Una vez que la aplicación esté ejecutándose, puedes acceder a:

- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **OpenAPI JSON**: http://localhost:8080/v3/api-docs

## Ejecución

```bash
# Compilar el proyecto
./mvnw clean compile

# Ejecutar la aplicación
./mvnw spring-boot:run
```

## Ventajas de esta Arquitectura

1. **Independencia Tecnológica**: El dominio puede funcionar sin Spring, JPA u otros frameworks
2. **Testabilidad**: Fácil crear tests unitarios sin necesidad de base de datos o contexto de Spring
3. **Mantenibilidad**: Separación clara de responsabilidades por agregados
4. **Escalabilidad**: Fácil agregar nuevos agregados sin afectar los existentes
5. **Flexibilidad**: Cambiar la tecnología de persistencia o presentación sin afectar el dominio

## Próximos Pasos

- [ ] Agregar tests unitarios para casos de uso
- [ ] Agregar tests de integración para adaptadores
- [ ] Implementar persistencia con JPA real (reemplazar InMemory)
- [ ] Agregar validaciones más robustas
- [ ] Implementar paginación y filtros avanzados
