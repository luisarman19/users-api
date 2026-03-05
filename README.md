USER - API

# Tecnologías utilizadas

- Java 17
- Spring Boot
- Maven
- Docker
- Swagger / OpenAPI
- Lombok

# Funcionalidades

La API incluye las siguientes características:

- CRUD completo de usuarios
- Ordenamiento dinámico de resultados
- Filtrado dinámico de usuarios
- Autenticación mediante `tax_id` y contraseña
- Contraseñas cifradas con AES
- Validación de RFC (tax_id)
- Validación de formato de teléfono
- Documentación automática con Swagger
- Ejecución mediante Docker

---

# Endpoints disponibles

| Método | Endpoint | Descripción |
|------|------|------|
| GET | `/users` | Obtener todos los usuarios |
| POST | `/users` | Crear un usuario |
| PATCH | `/users/{id}` | Actualizar un usuario |
| DELETE | `/users/{id}` | Eliminar un usuario |
| POST | `/users/login` | Autenticación de usuario |

---

# Ordenamiento de resultados

Permite ordenar los usuarios por diferentes campos.

   EJEMPLO:
   GET /users?sortedBy=name

Campos disponibles:

- id
- email
- name
- phone
- taxId
- createdAt

# Filtrado dinámico

La API permite filtrar usuarios usando el siguiente formato:


/users?filter=campo+operador+valor


Operadores disponibles:

| Operador | Descripción |
|------|------|
co | contiene |
eq | igual |
sw | empieza con |
ew | termina con |

Ejemplos:
GET /users?filter=name+co+user
GET /users?filter=email+ew+mail.com
GET /users?filter=phone+sw+55


# Autenticación

Endpoint:
POST /users/login


Body de ejemplo:
     json
{
  "taxId": "AARR990101XXX",
  "password": "123456"
}
Las contraseñas se almacenan cifradas con AES y no se devuelven en las respuestas de la API.


# La documentación interactiva se genera automáticamente con Swagger.

Disponible en:
http://localhost:8080/swagger-ui.html

# Ejecutar el proyecto localmente

1.- Compilar el proyecto:

./mvnw clean package

2- Ejecutar la aplicación:

./mvnw spring-boot:run

3- La API estará disponible en:

http://localhost:8080/users

# Ejecutar con Docker

1- Construir la imagen:

docker build -t users-api .

2.- Ejecutar el contenedor:

docker run -p 8080:8080 users-api

3- La API estará disponible en:

http://localhost:8080

# Estructura del proyecto
users-api
│
├── src
│   ├── controller
│   ├── service
│   ├── repository
│   ├── model
│   └── dto
│
├── Dockerfile
├── pom.xml
├── README.md
└── JAVA.postman_collection.json

# Autor
Luis Armando Hernández Gudiño