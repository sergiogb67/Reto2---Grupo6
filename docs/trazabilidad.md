# Trazabilidad de una funcionalidad

<!-- LAB 05: elegid una funcionalidad completa del RETO y usad nombres reales
     que existan en el código, la base de datos y la web. -->

**Funcionalidad:** registro y consulta de voluntarios y misiones de rescate

| Capa | Elemento                                                               | Detalle                                                                                                                       |
| ---- | ---------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------- |
| Web  | `inicio.html` / `Las Misiones.html` / `DonarAhora.html`                | Enlaces del menú `.opciones` y tarjetas `.Noticia` que permiten acceder a la información de las misiones y recursos del buque |
| Java | `Usuario.java`, `Mision.java`, `Reto.java` (`programacion/src/reto/`)  | Clases del paquete `reto` encargadas de estructurar y gestionar los datos de usuarios y misiones                              |
| BBDD | tablas `voluntario`, `ruta`, `voluntario_ruta`, `rescate`, `rescatado` | Esquema `gestion_rescates` en MySQL con claves primarias (`PK`), foráneas (`FK`) y restricciones de integridad                |

## Recorrido

El usuario navega desde la interfaz web (estilizada con `RETO.css` y organizada mediante el menú `.opciones`) hacia la sección de misiones o información de rescate. En la capa de aplicación, las clases del paquete `reto` (`Usuario.java`, `Mision.java` y `Reto.java`) gestionan la lógica y los datos del sistema. Finalmente, la información persistente se apoya en las tablas `voluntario`, `ruta` y la intermedia `voluntario_ruta` de MySQL; si falta algún dato obligatorio o se intenta duplicar o romper una relación, las restricciones y claves foráneas impiden el guardado inconsistente.
