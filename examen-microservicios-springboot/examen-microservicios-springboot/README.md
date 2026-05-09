# Examen Práctico - Microservicios con Spring Boot y Eureka

Proyecto listo para abrir en IntelliJ IDEA. Contiene tres módulos Maven:

- `eureka-server`: servidor de descubrimiento Netflix Eureka.
- `ms-clientes`: microservicio generado con apoyo de IA mediante skill/prompt estructurado.
- `ms-productos`: microservicio desarrollado manualmente con arquitectura por capas.

## Tecnologías

- Java 17
- Spring Boot 3.3.5
- Spring Cloud 2023.0.3
- Spring Web
- Spring Data JPA
- H2 Database
- Jakarta Validation
- Netflix Eureka
- Maven

## Cómo ejecutar en IntelliJ IDEA

1. Descomprimir el ZIP.
2. Abrir IntelliJ IDEA.
3. Seleccionar **File > Open**.
4. Elegir la carpeta `examen-microservicios-springboot`.
5. Esperar que Maven descargue las dependencias.
6. Ejecutar primero `EurekaServerApplication`.
7. Luego ejecutar `ClientesApplication`.
8. Luego ejecutar `ProductosApplication`.
9. Abrir el dashboard de Eureka:

```text
http://localhost:8761
```

Deben aparecer registrados:

```text
MS-CLIENTES
MS-PRODUCTOS
```

## Puertos

| Servicio | Puerto |
|---|---:|
| Eureka Server | 8761 |
| ms-clientes | 8081 |
| ms-productos | 8082 |

## Endpoints principales

### ms-clientes

```text
GET     http://localhost:8081/api/clientes?page=0&size=5
GET     http://localhost:8081/api/clientes/1
GET     http://localhost:8081/api/clientes/buscar?valor=juan
POST    http://localhost:8081/api/clientes
PUT     http://localhost:8081/api/clientes/1
PATCH   http://localhost:8081/api/clientes/1/estado
DELETE  http://localhost:8081/api/clientes/1
```

### ms-productos

```text
GET     http://localhost:8082/api/productos
GET     http://localhost:8082/api/productos/1
POST    http://localhost:8082/api/productos
```

## Evidencia del uso de IA - Skill utilizado para ms-clientes

```text
Actúa como un experto en Spring Boot y arquitectura de microservicios. 
Necesito que generes un microservicio llamado ms-clientes usando Spring Boot, Java 17 y arquitectura por capas.

El microservicio debe tener las siguientes capas:
- controller
- service
- service.impl
- repository
- entity
- dto
- exception
- validations

Debe implementar una API REST completa para la entidad Cliente con los siguientes campos:
id, nombre, email, telefono, direccion y estado.

Los endpoints requeridos son:
- GET para listar clientes con paginación
- GET por ID
- GET por nombre o email
- POST para crear cliente
- PUT para actualizar cliente completo
- PATCH para actualizar parcialmente el estado del cliente
- DELETE para eliminar cliente

Requisitos técnicos:
- Usar Spring Web
- Usar Spring Data JPA
- Usar base de datos H2
- Manejar JSON
- Usar inyección de dependencias
- Implementar validaciones con Jakarta Validation
- Manejar excepciones cuando no exista un cliente
- Registrar el microservicio en Eureka
- Usar nombres claros y buenas prácticas

Genera el código organizado por clases y paquetes.
```

## Cuerpos JSON de prueba

### Crear cliente

```json
{
  "nombre": "Juan Perez",
  "email": "juan@gmail.com",
  "telefono": "0999999999",
  "direccion": "Quito",
  "estado": true
}
```

### Actualizar estado de cliente

```json
{
  "estado": false
}
```

### Crear producto

```json
{
  "nombre": "Laptop Lenovo",
  "descripcion": "Laptop para desarrollo de software",
  "precio": 850.50,
  "stock": 10,
  "estado": true
}
```

## Defensa sugerida

El proyecto está compuesto por dos microservicios independientes desarrollados con Spring Boot. El microservicio `ms-clientes` fue generado con apoyo de IA mediante un skill estructurado y cumple operaciones CRUD completas, búsqueda por nombre o email, paginación y actualización parcial. El microservicio `ms-productos` fue desarrollado manualmente y aplica arquitectura por capas: controller, service, service.impl, repository, entity, validations y exception. Ambos microservicios manejan JSON, usan inyección de dependencias, persistencia con JPA y se registran correctamente en Netflix Eureka.
