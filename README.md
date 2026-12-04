# Reto2---Grupo6

# RETO 2

# Sistema de Gestión de Rescates y Atención Médica

Aplicación interdisciplinar para coordinar equipos de voluntarios en rutas de búsqueda y registrar intervenciones de rescate en tiempo real. El sistema permite documentar los datos de las personas rescatadas, generar sus fichas médicas con las constantes vitales iniciales y realizar el seguimiento de los tratamientos prescritos por el personal sanitario.

## Equipo

| Nombre y apellidos | Usuario GitHub | Rol / Responsabilidad principal    |
| :----------------- | :------------- | :--------------------------------- |
| [Beñat]            | [@ikodd-pixel] | [Ej. Bases de Datos / Backend]     |
| [Sergio]           | [@sergiogb67]  | [Ej. Programación Java]            |
| [Hegoi]            | [@Hegoi123]    | [Ej. Web HTML/CSS y Documentación] |

## Estructura del repositorio

| Ruta            | Módulo                 | Contenido                                                                                    |
| :-------------- | :--------------------- | :------------------------------------------------------------------------------------------- |
| `bbdd/sql/`     | Bases de Datos         | Scripts de creación del esquema (`01-esquema.sql`) y carga de datos (`02-datos-prueba.sql`). |
| `programacion/` | Programación           | Código fuente en Java de la lógica de negocio y gestión de entidades.                        |
| `web/`          | Lenguajes de Marcas    | Páginas HTML y hojas de estilo CSS de la interfaz del sistema.                               |
| `docs/`         | Documentación          | Documentación técnica completa (modelo E-R, diccionario, arquitectura y decisiones).         |
| `evidencias/`   | Entornos de Desarrollo | Capturas de pantalla y pruebas de ejecución de los laboratorios.                             |

## Índice de documentación

### General
* [Decisiones técnicas](docs/decisiones-tecnicas.md)
* [Tareas pendientes](docs/pendientes.md)
* [Matriz de trazabilidad](docs/trazabilidad.md)

### Bases de Datos
* [Índice de Bases de Datos](docs/bbdd/README.md)
* [Modelo Relacional](docs/bbdd/modelo-relacional.md)
* [Diccionario de Datos](docs/bbdd/diccionario-datos.md)
* [Script de creación de tablas (SQL)](bbdd/sql/01-esquema.sql)
* [Script de datos de prueba (SQL)](bbdd/sql/02-datos-prueba.sql)

### Web (HTML / CSS)
* [Índice Web](docs/web/README.md)
* [Estructura y mapa de navegación](docs/web/estructura.md)
* [Guía de estilos](docs/web/estilos.md)