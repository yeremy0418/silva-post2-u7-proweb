# silva-post2-u7 — API REST CRUD con Spring Boot

**Programación Web · Unidad 7: Spring Boot Básico · Post-Contenido 2**  
Universidad de Santander (UDES) · Ingeniería de Sistemas · 2026

---

## Descripción

API REST completa desarrollada con **Spring Boot 3** que expone operaciones CRUD sobre una colección de **Productos** almacenada en memoria. Implementa `@RestController` y `ResponseEntity` para devolver los códigos HTTP correctos en cada operación, y `@RestControllerAdvice` para el manejo global de errores.

---

## Estructura del proyecto

```
src/
└── main/
    ├── java/com/universidad/apiproductos/
    │   ├── ApiproductosApplication.java      ← Punto de entrada Spring Boot
    │   ├── model/
    │   │   └── Producto.java                 ← Entidad / POJO serializable a JSON
    │   ├── service/
    │   │   └── ProductoService.java          ← Lógica de negocio, colección en memoria
    │   └── controller/
    │       ├── ProductoApiController.java    ← Endpoints CRUD (@RestController)
    │       └── GlobalExceptionHandler.java  ← Manejo global de errores (@RestControllerAdvice)
    └── resources/
        └── application.properties           ← Configuración del servidor
```

---

## Requisitos

| Requisito | Versión |
|-----------|---------|
| Java JDK  | 17 o superior |
| Maven     | 3.8+ (o usar `mvnw`) |

---

## Ejecución

```bash
# Clonar el repositorio
git clone https://github.com/<tu-usuario>/silva-post2-u7.git
cd silva-post2-u7

# Ejecutar con Maven
mvn spring-boot:run
```

La API quedará disponible en `http://localhost:8080`.

---

## Endpoints

| Método | URL | Código éxito | Código error | Descripción |
|--------|-----|:---:|:---:|-------------|
| GET | `/api/productos` | 200 OK | — | Lista completa de productos |
| GET | `/api/productos/{id}` | 200 OK | 404 | Producto por ID |
| POST | `/api/productos` | 201 Created | 400 | Crear nuevo producto |
| PUT | `/api/productos/{id}` | 200 OK | 404 | Actualizar producto existente |
| DELETE | `/api/productos/{id}` | 204 No Content | 404 | Eliminar producto |

---

## Ejemplos con Postman / curl

### GET — Listar todos
```
GET http://localhost:8080/api/productos
```
Respuesta `200 OK`:
```json
[
  { "id": 1, "nombre": "Laptop",  "descripcion": "Laptop 15 pulgadas",  "precio": 1299.99 },
  { "id": 2, "nombre": "Mouse",   "descripcion": "Mouse inalámbrico",   "precio": 29.99 }
]
```

### POST — Crear producto
```
POST http://localhost:8080/api/productos
Content-Type: application/json

{
  "nombre": "Monitor",
  "descripcion": "Monitor 27 pulgadas 4K",
  "precio": 499.99
}
```
Respuesta `201 Created`:
```json
{ "id": 3, "nombre": "Monitor", "descripcion": "Monitor 27 pulgadas 4K", "precio": 499.99 }
```

### PUT — Actualizar producto
```
PUT http://localhost:8080/api/productos/3
Content-Type: application/json

{
  "nombre": "Monitor Curvo",
  "descripcion": "Monitor curvo 32 pulgadas QHD",
  "precio": 699.99
}
```
Respuesta `200 OK`:
```json
{ "id": 3, "nombre": "Monitor Curvo", "descripcion": "Monitor curvo 32 pulgadas QHD", "precio": 699.99 }
```

### DELETE — Eliminar producto
```
DELETE http://localhost:8080/api/productos/3
```
Respuesta `204 No Content` (sin cuerpo).

### GET — ID inexistente
```
GET http://localhost:8080/api/productos/999
```
Respuesta `404 Not Found`:
```json
{ "error": "Producto no encontrado: 999" }
```

---

## Verificación de Checkpoints

Las siguientes capturas demuestran el funcionamiento correcto de la API en todos los escenarios:

### ✓ El proyecto arranca sin errores

![Project-starts-without-errors](./capturas/Project-starts-without-errors.png)

**Resultado esperado:** Mensaje de logs indicando `Started ApiproductosApplication en X seconds`.

---

### ✓ GET /api/productos retorna 200 OK con la lista completa en formato JSON

![GET-api-productos-returns-200-OK](./capturas/GET-api-productos-returns-200-OK.png)

**Resultado esperado:** Status `200 OK`, lista de productos con estructura JSON válida.

---

### ✓ POST /api/productos con un JSON válido retorna 201 Created con el objeto creado incluyendo el ID asignado

![POST-api-productos-returns-201-Created](./capturas/POST-api-productos-returns-201-Created.png)

**Resultado esperado:** Status `201 Created`, objeto retornado con `id` asignado automáticamente.

---

### ✓ PUT /api/productos/{id} con un ID existente retorna 200 OK con los datos actualizados

![PUT-api-productos-id-returns-200-OK](./capturas/PUT-api-productos-id-returns-200-OK.png)

**Resultado esperado:** Status `200 OK`, objeto actualizado con los nuevos valores.

---

### ✓ DELETE /api/productos/{id} retorna 204 No Content y el elemento ya no aparece en la lista

![DELETE-api-productos-id-returns-204-NoContent](./capturas/DELETE-api-productos-id-returns-204-NoContent.png)

**Resultado esperado:** Status `204 No Content` con cuerpo vacío.

---

## Componentes clave

- **`Producto`** — POJO con campos `id`, `nombre`, `descripcion`, `precio`. Jackson lo serializa automáticamente a JSON.
- **`ProductoService`** — Bean `@Service` que mantiene la lista en memoria con un `AtomicLong` para IDs autoincremental.
- **`ProductoApiController`** — `@RestController` mapeado a `/api/productos`. Cada método retorna `ResponseEntity<T>` con el estado HTTP apropiado.
- **`GlobalExceptionHandler`** — `@RestControllerAdvice` que captura `RuntimeException` y responde con JSON `{"error": "..."}` en lugar del HTML por defecto de Spring.
