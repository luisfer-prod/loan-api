# Loan Requests API – Spring Boot

API REST sencilla para gestionar solicitudes de préstamos personales.
Permite crear solicitudes, consultarlas y modificar su estado siguiendo un flujo definido.
No se utiliza base de datos; el almacenamiento es en memoria.

---

## Requisitos

- Java 17 (o Java 11+)
- Maven

---

## Ejecución de la API

Ejecutar el proyecto con:

```bash
mvn spring-boot:run

```

La API quedará disponible en:

```
http://localhost:8080
```
Endpoints
1) Crear solicitud
POST /api/loans

```
curl -X POST "http://localhost:8080/api/loans" \
  -H "Content-Type: application/json" \
  --data "{\"applicantName\":\"Luis Rollan\",\"amount\":5000,\"currency\":\"EUR\",\"documentId\":\"99999999X\"}"
Respuesta:
201 Created con la solicitud creada (estado inicial PENDING).
```
2) Listar solicitudes
GET /api/loans

```
curl "http://localhost:8080/api/loans"
```
3) Consultar solicitud por id
GET /api/loans/{id}


```
curl "http://localhost:8080/api/loans/{id}"
```
4) Modificar estado de una solicitud
PATCH /api/loans/{id}/status

Body:

```
{ "status": "APPROVED" }
```
Ejemplo:

```
curl -X PATCH "http://localhost:8080/api/loans/{id}/status" \
  -H "Content-Type: application/json" \
  --data "{\"status\":\"APPROVED\"}"
 ```
## Flujo de estados permitido

PENDING -> APPROVED

PENDING -> REJECTED

APPROVED -> CANCELED

Cualquier otra transición devuelve 400 Bad Request con un mensaje de error descriptivo.

## Arquitectura y decisiones técnicas
- Controller
Expone los endpoints REST y gestiona las peticiones HTTP.

- Service
Contiene la lógica de negocio, incluyendo la validación de las transiciones de estado.

- Repository (in-memory)
Almacenamiento en memoria mediante ConcurrentHashMap, cumpliendo el requisito de no usar base de datos.

- DTOs
Objetos de transferencia para desacoplar la API del modelo interno y controlar los datos de entrada y salida.

- Manejo de errores
Uso de @RestControllerAdvice para devolver respuestas HTTP 404 y 400 con mensajes claros.

## Mejoras / extensiones (con más tiempo)
### Funcionales
- Filtros y paginación en el listado (status, documentId, fechas, etc.).

- Auditoría / historial de cambios de estado por solicitud.

- Gestión de roles (cliente / gestor) y autenticación.

### Técnicas / arquitectura
- Persistencia con H2 o PostgreSQL usando Spring Data JPA.

- Documentación automática de la API con OpenAPI / Swagger.

- Tests unitarios (Service) e integración (MockMvc).

- Dockerización de la aplicación y pipeline de CI con GitHub Actions.

