# 📚 Challenge Literalura

<p align="left">
   <img src="https://img.shields.io/badge/STATUS-TERMINADO-green">
   <img src="https://img.shields.io/badge/JAVA-17-orange">
   <img src="https://img.shields.io/badge/SPRING%20BOOT-3-brightgreen">
   <img src="https://img.shields.io/badge/POSTGRESQL-DB-blue">
</p>

## 📝 Descripción

Literalura es una aplicación de consola desarrollada en Java con Spring Boot que permite a los usuarios buscar libros, consultar información de autores y generar estadísticas literarias.

La aplicación consume la **API de Gutendex** para obtener datos de libros y almacena el historial de búsquedas en una base de datos relacional **PostgreSQL**, garantizando la persistencia de la información.

## ✨ Funcionalidades

1.  **🔍 Buscar libro por título:** Consulta la API externa y guarda el libro y su autor en la base de datos local.
2.  **📋 Listar libros registrados:** Muestra todos los libros que han sido buscados y guardados.
3.  **👥 Listar autores registrados:** Muestra los autores almacenados con sus fechas de vida.
4.  **📅 Autores vivos en un año:** Permite ingresar un año y filtra qué autores estaban vivos en ese momento.
5.  **🌍 Listar libros por idioma:** Filtra la colección local por idioma (ES, EN, FR, PT, etc.).

## 🛠️ Tecnologías Utilizadas

* **Java 17** - Lenguaje de programación.
* **Spring Boot 3.2.3** - Framework para el desarrollo backend.
* **Spring Data JPA** - Para la persistencia de datos y mapeo objeto-relacional (ORM).
* **PostgreSQL** - Motor de base de datos.
* **Jackson** - Biblioteca para el mapeo de JSON a objetos Java.
* **Maven** - Gestor de dependencias.
* **Gutendex API** - Fuente de datos de libros (Proyecto Gutenberg).

## 🚀 Cómo ejecutar el proyecto

1.  Clonar el repositorio:
    ```bash
    git clone [https://github.com/TU_USUARIO/Challenge-Literalura.git](https://github.com/TU_USUARIO/Challenge-Literalura.git)
    ```
2.  Configurar las variables de entorno o el archivo `src/main/resources/application.properties` con tus credenciales de PostgreSQL:
    ```properties
    spring.datasource.url=jdbc:postgresql://localhost:5432/literalura_db
    spring.datasource.username=tu_usuario
    spring.datasource.password=tu_contraseña
    ```
3.  Ejecutar la aplicación desde tu IDE o mediante consola:
    ```bash
    mvn spring-boot:run
    ```
---