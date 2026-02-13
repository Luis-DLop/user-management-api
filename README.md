API REST desarrollada con Spring Boot para la gestión de usuarios.
Permite crear, consultar y eliminar usuarios mediante endpoints HTTP.

---

## TECNOLOGÍAS

- Java 21
- Spring Boot
- Spring Data JPA
- Maven
- MySQL 
- Postman 

---

## ARQUITECTURA

El proyecto sigue una arquitectura en capas:

- Controller 
- Service 
- Repository 
- Entity 
- DTO 

---

## ENDPOINTS

### Crear usuario
POST /usuarios

### Obtener todos los usuarios
GET /usuarios

### Obtener usuario por ID
GET /usuarios/{id}

### Eliminar usuario
DELETE /usuarios/{id}

---

## EJECUCIÓN DEL PROYECTO

1. Clonar el repositorio:
   git clone https://github.com/Luis-DLop/user-management-api

2. Entrar al proyecto:
   cd user-management-api

3. Ejecutar:
   mvn spring-boot:run

El servidor iniciará en:
http://localhost:8080

---

## AUTOR

Desarrollado por Lopez Bernabe Luis