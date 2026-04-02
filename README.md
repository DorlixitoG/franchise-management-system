Sistema de Gestión de Franquicias

Sistema de gestión de franquicias desarrollado con Spring Boot 3.2, WebFlux (programación reactiva) y MongoDB Atlas, siguiendo los principios de Clean Architecture.

📋 Tabla de Contenidos

Descripción

Arquitectura

Tecnologías

Requisitos Previos

Estructura del Proyecto

Instalación y Configuración

Ejecución

Endpoints API

Ejemplos de Uso

Testing

Docker

📖 Descripción

Este sistema permite gestionar franquicias, sucursales y productos con las siguientes funcionalidades:

✅ Crear franquicias

✅ Agregar sucursales a franquicias

✅ Agregar productos a sucursales

✅ Eliminar productos de sucursales

✅ Modificar stock de productos

✅ Consultar productos con mayor stock por sucursal

✅ Actualizar nombre de franquicia (Plus)

✅ Actualizar nombre de sucursal (Plus)

✅ Actualizar nombre de producto (Plus)

🏗️ Arquitectura

El proyecto implementa Clean Architecture con las siguientes capas:

franchise-management-system/
├── domain/              # Capa de Dominio (Entidades, Interfaces, Excepciones)
│   ├── model/          # Entidades de negocio (Franchise, Branch, Product)
│   ├── repository/     # Interfaces de repositorio
│   └── exception/      # Excepciones de dominio
├── application/         # Capa de Aplicación (Casos de Uso)
│   ├── service/        # Servicios de negocio
│   └── dto/           # DTOs de request/response
└── infrastructure/      # Capa de Infraestructura (Implementaciones)
├── persistence/    # Implementaciones de repositorio (MongoDB)
└── web/           # Controllers REST

Principios de Clean Architecture:

Independencia de frameworks: La lógica de negocio no depende de Spring o MongoDB

Testeable: Los casos de uso pueden testearse sin UI, DB o frameworks externos

Independencia de UI: La UI puede cambiar sin afectar el resto del sistema

Independencia de Base de Datos: Se puede cambiar MongoDB por otra BD sin afectar las reglas de negocio

🛠️ Tecnologías

Java 17

Spring Boot 3.2.5

Spring WebFlux (Programación Reactiva)

Spring Data MongoDB Reactive

MongoDB Atlas (Base de datos en la nube)

Project Lombok

Maven

JUnit 5 & Mockito (Testing)

Reactor Test (Testing reactivo)

Docker & Docker Compose

📦 Requisitos Previos
Opción 1: Ejecución Local con Maven

Java 17 o superior

Maven 3.8+ o usar el wrapper incluido (./mvnw)

Conexión a Internet (para acceder a MongoDB Atlas)

Opción 2: Ejecución con Docker

Docker 20.10+

Docker Compose 2.0+

📂 Estructura del Proyecto
franchise-management-system/
├── src/
│   ├── main/
│   │   ├── java/com/accenture/franchise/
│   │   │   ├── domain/
│   │   │   │   ├── model/
│   │   │   │   │   ├── Franchise.java
│   │   │   │   │   ├── Branch.java
│   │   │   │   │   └── Product.java
│   │   │   │   ├── repository/
│   │   │   │   │   ├── FranchiseRepository.java
│   │   │   │   │   └── BranchRepository.java
│   │   │   │   └── exception/
│   │   │   │       ├── ResourceNotFoundException.java
│   │   │   │       ├── InvalidOperationException.java
│   │   │   │       └── ErrorResponse.java
│   │   │   ├── application/
│   │   │   │   ├── service/
│   │   │   │   │   ├── FranchiseService.java
│   │   │   │   │   ├── BranchService.java
│   │   │   │   │   └── DtoMapper.java
│   │   │   │   └── dto/
│   │   │   │       ├── CreateFranchiseRequest.java
│   │   │   │       ├── CreateBranchRequest.java
│   │   │   │       ├── CreateProductRequest.java
│   │   │   │       ├── UpdateStockRequest.java
│   │   │   │       ├── FranchiseResponse.java
│   │   │   │       ├── BranchResponse.java
│   │   │   │       ├── ProductResponse.java
│   │   │   │       └── TopStockProductResponse.java
│   │   │   ├── infrastructure/
│   │   │   │   ├── persistence/
│   │   │   │   │   ├── MongoFranchiseRepository.java
│   │   │   │   │   ├── MongoBranchRepository.java
│   │   │   │   │   ├── FranchiseRepositoryImpl.java
│   │   │   │   │   └── BranchRepositoryImpl.java
│   │   │   │   └── web/
│   │   │   │       ├── FranchiseController.java
│   │   │   │       ├── BranchController.java
│   │   │   │       └── GlobalExceptionHandler.java
│   │   │   ├── config/
│   │   │   │   ├── WebFluxConfig.java
│   │   │   │   └── MongoConfig.java
│   │   │   └── FranchiseManagementApplication.java
│   │   └── resources/
│   │       └── application.yml
│   └── test/
│       └── java/com/accenture/franchise/
│           ├── service/
│           │   ├── FranchiseServiceTest.java
│           │   └── BranchServiceTest.java
│           ├── controller/
│           │   ├── FranchiseControllerTest.java
│           │   └── BranchControllerTest.java
│           └── repository/
│               └── RepositoryTest.java
├── Dockerfile
├── docker-compose.yml
├── pom.xml
├── README.md
└── PLUS_IMPLEMENTATION_GUIDE.md

⚙️ Instalación y Configuración
1. Clonar el Repositorio
   git clone <repository-url>
   cd franchise-management-system

2. Configuración de MongoDB Atlas

La aplicación debe ser configurada para usar MongoDB Atlas. La cadena de conexión está en src/main/resources/application.yml:

spring:
data:
mongodb:
uri: mongodb+srv://<USUARIO>:<CONTRASEÑA>@cluster0.xw315ic.mongodb.net/?appName=Cluster0
database: franchise_db


Nota: En producción, se recomienda usar variables de entorno para las credenciales.

3. Construir el Proyecto
# Con Maven instalado
mvn clean install

# O usando el Maven Wrapper
./mvnw clean install

🚀 Ejecución
Opción 1: Ejecutar con Maven
# Con Maven instalado
mvn spring-boot:run

# O usando el Maven Wrapper
./mvnw spring-boot:run


La aplicación estará disponible en: http://localhost:8080

Opción 2: Ejecutar el JAR
# Primero construir el proyecto
mvn clean package

# Ejecutar el JAR
java -jar target/franchise-management-system-1.0.0.jar

Opción 3: Ejecutar con Docker Compose
# Construir y ejecutar
docker-compose up --build

# Ejecutar en segundo plano
docker-compose up -d

# Ver logs
docker-compose logs -f

# Detener
docker-compose down


La aplicación estará disponible en: http://localhost:8080

🔌 Endpoints API
Base URL
http://localhost:8080

1. Crear Franquicia
   POST /franchises
   Content-Type: application/json

{
"name": "McDonald's"
}


Respuesta (201 Created):

{
"id": "507f1f77bcf86cd799439011",
"name": "McDonald's",
"branchIds": []
}

2. Agregar Sucursal a Franquicia
   POST /franchises/{franchiseId}/branches
   Content-Type: application/json

{
"name": "Sucursal Centro"
}


Respuesta (201 Created):

{
"id": "507f1f77bcf86cd799439012",
"name": "Sucursal Centro",
"franchiseId": "507f1f77bcf86cd799439011",
"products": []
}

3. Agregar Producto a Sucursal
   POST /branches/{branchId}/products
   Content-Type: application/json

{
"name": "Big Mac",
"stock": 100
}


Respuesta (201 Created):

{
"id": "507f1f77bcf86cd799439013",
"name": "Big Mac",
"stock": 100
}

4. Eliminar Producto de Sucursal
   DELETE /branches/{branchId}/products/{productId}


Respuesta (204 No Content)

5. Modificar Stock de Producto
   PATCH /branches/{branchId}/products/{productId}/stock
   Content-Type: application/json

{
"stock": 150
}


Respuesta (200 OK):

{
"id": "507f1f77bcf86cd799439013",
"name": "Big Mac",
"stock": 150
}

6. Obtener Productos con Mayor Stock por Sucursal
   GET /franchises/{franchiseId}/top-stock-products


Respuesta (200 OK):

{
"franchiseName": "McDonald's",
"branches": [
{
"branchId": "507f1f77bcf86cd799439012",
"branchName": "Sucursal Centro",
"topProduct": {
"id": "507f1f77bcf86cd799439013",
"name": "Big Mac",
"stock": 150
}
}
]
}

7. Actualizar Nombre de Franquicia (Plus)
   PATCH /franchises/{franchiseId}/name
   Content-Type: application/json

{
"name": "Burger King"
}


Respuesta (200 OK):

{
"id": "507f1f77bcf86cd799439011",
"name": "Burger King",
"branchIds": ["507f1f77bcf86cd799439012"]
}

8. Actualizar Nombre de Sucursal (Plus)
   PATCH /branches/{branchId}/name
   Content-Type: application/json

{
"name": "Sucursal Norte"
}


Respuesta (200 OK):

{
"id": "507f1f77bcf86cd799439012",
"name": "Sucursal Norte",
"franchiseId": "507f1f77bcf86cd799439011",
"products": []
}

9. Actualizar Nombre de Producto (Plus)
   PATCH /branches/{branchId}/products/{productId}/name
   Content-Type: application/json

{
"name": "McFlurry Oreo"
}


Respuesta (200 OK):

{
"id": "507f1f77bcf86cd799439013",
"name": "McFlurry Oreo",
"stock": 100
}

Endpoints Adicionales
Obtener todas las franquicias
GET /franchises

Obtener una franquicia por ID
GET /franchises/{franchiseId}

Obtener todas las sucursales
GET /branches

Obtener una sucursal por ID
GET /branches/{branchId}

📝 Ejemplos de Uso
Ejemplo completo con cURL
# 1. Crear una franquicia
curl -X POST http://localhost:8080/franchises \
-H "Content-Type: application/json" \
-d '{"name":"McDonald'\''s"}'

# Respuesta: {"id":"abc123","name":"McDonald's","branchIds":[]}

# 2. Agregar sucursal a la franquicia
curl -X POST http://localhost:8080/franchises/abc123/branches \
-H "Content-Type: application/json" \
-d '{"name":"Sucursal Centro"}'

# Respuesta: {"id":"def456","name":"Sucursal Centro","franchiseId":"abc123","products":[]}

# 3. Agregar producto a la sucursal
curl -X POST http://localhost:8080/branches/def456/products \
-H "Content-Type: application/json" \
-d '{"name":"Big Mac","stock":100}'

# 4. Agregar otro producto
curl -X POST http://localhost:8080/branches/def456/products \
-H "Content-Type: application/json" \
-d '{"name":"McFlurry","stock":50}'

# 5. Modificar stock de un producto
curl -X PATCH http://localhost:8080/branches/def456/products/ghi789/stock \
-H "Content-Type: application/json" \
-d '{"stock":150}'

# 6. Obtener productos con mayor stock
curl http://localhost:8080/franchises/abc123/top-stock-products

# 7. Eliminar un producto
curl -X DELETE http://localhost:8080/branches/def456/products/ghi789

# 8. Actualizar nombre de la franquicia (Plus)
curl -X PATCH http://localhost:8080/franchises/abc123/name \
-H "Content-Type: application/json" \
-d '{"name":"Burger King"}'

# 9. Actualizar nombre de una sucursal (Plus)
curl -X PATCH http://localhost:8080/branches/def456/name \
-H "Content-Type: application/json" \
-d '{"name":"Sucursal Norte"}'

# 10. Actualizar nombre de un producto (Plus)
curl -X PATCH http://localhost:8080/branches/def456/products/ghi789/name \
-H "Content-Type: application/json" \
-d '{"name":"McFlurry Oreo"}'

Ejemplo con Postman

Importar la colección de endpoints

Configurar la variable de entorno base_url = http://localhost:8080

Ejecutar los requests en orden

🧪 Testing
Ejecutar todos los tests
mvn test

Ejecutar tests específicos
# Tests de servicios
mvn test -Dtest=FranchiseServiceTest

# Tests de controllers
mvn test -Dtest=FranchiseControllerTest

# Tests de repositorios (requiere MongoDB)
mvn test -Dtest=RepositoryTest

Cobertura de Tests

El proyecto incluye:

Unit Tests de Servicios: Usan Mockito para simular repositorios

Unit Tests de Controllers: Usan @WebFluxTest para tests de endpoints

Integration Tests de Repositorios: Usan @DataMongoTest (requieren MongoDB)

Tests Reactivos: Usan StepVerifier de Project Reactor

🐳 Docker
Construcción de la Imagen
docker build -t franchise-management-system .

Ejecución del Contenedor
docker run -p 8080:8080 franchise-management-system

Docker Compose (Recomendado)
# Iniciar servicios
docker-compose up -d

# Ver logs
docker-compose logs -f franchise-app

# Detener servicios
docker-compose down

# Reconstruir imagen
docker-compose up --build

Variables de Entorno en Docker

Puedes sobrescribir la configuración usando variables de entorno:

docker run -p 8080:8080 \
-e SPRING_DATA_MONGODB_URI=<tu-connection-string> \
-e SPRING_DATA_MONGODB_DATABASE=franchise_db \
franchise-management-system

🔒 Manejo de Errores

La aplicación maneja errores de forma centralizada con GlobalExceptionHandler:

Error 404 - Recurso No Encontrado
{
"timestamp": "2024-04-02T10:30:00",
"status": 404,
"error": "Not Found",
"message": "Franquicia con ID 'abc123' no encontrado",
"path": "/franchises/abc123"
}

Error 400 - Validación
{
"timestamp": "2024-04-02T10:30:00",
"status": 400,
"error": "Validation Error",
"message": "name: El nombre de la franquicia es obligatorio",
"path": "/franchises"
}

Error 500 - Error Interno
{
"timestamp": "2024-04-02T10:30:00",
"status": 500,
"error": "Internal Server Error",
"message": "Ocurrió un error inesperado",
"path": "/franchises"
}

👨‍💻 Desarrollo
Recomendaciones para Desarrollo Local

IntelliJ IDEA: Importar como proyecto Maven

VS Code: Instalar extensiones de Java, Spring Boot y Lombok

Lombok: Configurar el plugin de Lombok en tu IDE

🐛 Solución de Problemas
Error de conexión a MongoDB

Verificar que la connection string sea correcta

Asegurar que tu IP esté en la lista blanca de MongoDB Atlas

Verificar conexión a Internet

Error al construir el proyecto
# Limpiar y reconstruir
mvn clean install -U

Tests fallando
# Ejecutar tests con más información
mvn test -X

📄 Licencia

Este proyecto fue desarrollado como parte de una prueba técnica para Accenture.

📧 Contacto

Para preguntas o sugerencias sobre este proyecto, por favor contacta a:

Kevin Vásquez – desarrollador del proyecto
Email: vbkevin.iesanpablo@gmail.com
LinkedIn: https://www.linkedin.com/in/kevasquezbo/

Desarrollado con ❤️ usando Spring Boot y Clean Architecture