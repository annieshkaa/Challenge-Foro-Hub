# 💬 Foro Hub API

API REST desarrollada con **Java y Spring Boot** que simula el funcionamiento de un foro donde los usuarios pueden crear, consultar, actualizar y eliminar tópicos de discusión.

Este proyecto fue realizado como parte del **Challenge Back End de Alura**, con el objetivo de poner en práctica el desarrollo de APIs REST, manejo de bases de datos, validaciones y autenticación.

---

# 📖 Sobre el proyecto

Los foros son espacios fundamentales dentro de las plataformas educativas y comunidades online, ya que permiten a los usuarios compartir dudas, responder preguntas y colaborar entre sí.

**Foro Hub** replica el funcionamiento básico de este sistema a nivel de **backend**, permitiendo gestionar tópicos mediante una API REST que sigue las buenas prácticas de diseño y arquitectura.

---

# 🚀 Funcionalidades

La API permite realizar las siguientes operaciones sobre los tópicos del foro:

✔ Crear un nuevo tópico
✔ Listar todos los tópicos registrados
✔ Consultar un tópico específico
✔ Actualizar la información de un tópico
✔ Eliminar un tópico

Además, el sistema incluye:

* Validaciones de datos según reglas de negocio
* Persistencia de información en base de datos
* Sistema de autenticación y autorización para proteger los endpoints

---

# 🛠 Tecnologías utilizadas

* **Java**
* **Spring Boot**
* **Spring Web**
* **Spring Data JPA**
* **Spring Security**
* **Maven**
* **Base de datos relacional**
* **Git & GitHub**

---

# 📡 Endpoints de la API

| Método | Endpoint        | Descripción               |
| ------ | --------------- | ------------------------- |
| POST   | `/topicos`      | Crear un nuevo tópico     |
| GET    | `/topicos`      | Obtener todos los tópicos |
| GET    | `/topicos/{id}` | Obtener un tópico por ID  |
| PUT    | `/topicos/{id}` | Actualizar un tópico      |
| DELETE | `/topicos/{id}` | Eliminar un tópico        |

---

# 🔐 Seguridad

La API implementa **autenticación y autorización** para restringir el acceso a los recursos.
Solo usuarios autenticados pueden interactuar con los endpoints protegidos.

---

# ▶️ Cómo ejecutar el proyecto

### 1️⃣ Clonar el repositorio

```
git clone https://github.com/TU-USUARIO/foro-hub.git
```

### 2️⃣ Acceder al directorio

```
cd foro-hub
```

### 3️⃣ Ejecutar la aplicación

Podés ejecutarla desde:

* IntelliJ IDEA
* o usando Maven

La aplicación se ejecutará en:

```
http://localhost:8080
```

---

# 🧪 Pruebas de la API

Podés probar los endpoints utilizando herramientas como:

* **Postman**
* **Insomnia**
* **curl**

Ejemplo de request para crear un tópico:

```
POST /topicos
Content-Type: application/json

{
  "titulo": "Duda sobre Spring Boot",
  "mensaje": "¿Cómo funciona la inyección de dependencias?",
  "autor": "usuario",
  "curso": "Spring"
}
```

---

# 📚 Aprendizajes

Durante el desarrollo de este proyecto se aplicaron conceptos importantes como:

* Creación de APIs REST con Spring Boot
* Manejo de persistencia con JPA
* Validación de datos
* Autenticación y seguridad en APIs
* Buenas prácticas en estructura de proyectos backend
* Uso de Git y GitHub para control de versiones

---

# 👩‍💻 Autora

Proyecto desarrollado por **Annie Lehmann** como parte del programa de formación en **Backend con Java de Alura Latam**.
