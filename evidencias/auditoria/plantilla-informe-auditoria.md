# Auditoría de la documentación · Equipo <X>

<!-- LAB 07: copiad este archivo como auditoria-equipo-<X>.md y rellenadlo
     usando SOLO lo que hay en el repositorio auditado. -->

- **Auditado por:** Equipo <Y>
- **Repositorio y commit revisado:** <url> @ <hash>
- **Fecha:** <2026-11-xx>

## Checklist

| # | Comprobación | Sí / Parcial / No | Tiempo | Evidencia u observación |
| --- | --- | --- | --- | --- |
| 1 | Entiendo qué es el proyecto leyendo solo el README |SI | |README.md: explica que es una web y una app para gestionar datos de Euskal Encounter, y trae carpetas, herramientas, requisitos y pasos de arranque. La descripción es algo vaga. |
| 2 | Desde el README llego a toda la documentación sin enlaces rotos |Parcial | |Funcionan los enlaces a docs/bbdd/README.md, docs/programacion/README.md, docs/decisiones-tecnicas.md y docs/bbdd/diccionario-datos.md. Pulsa tú docs/web/README.md, docs/pendientes.md, docs/trazabilidad.md, evidencias/git/proceso.md, modelo-er.png y modelo-relacional.md |
| 3 | Identifico las clases Java principales y su responsabilidad |Parcial | |docs/programacion/README.md: solo lista una clase, Grupo4eva1 ("lanza el programa"). Pero decisiones-tecnicas.md (DT-03) dice que hay funciones de login, registro y menús, y eso no está explicado. |
| 4 | El Javadoc existe o se explica cómo generarlo, y se genera |Parcial | |docs/programacion/README.md explica cómo generar el Javadoc (Eclipse y terminal), pero el comando de terminal tiene <paquete-raiz> sin rellenar y un error de escritura en <ruta-del-JDK> |
| 5 | Entiendo el modelo de datos: entidades, relaciones y cardinalidades |Por comprobar | |docs/bbdd/README.md solo lista las 6 tablas (usuarios, eventos, invitados, asientos, eventos_usuarios, eventos_invitados) y enlaza modelo-er.png y modelo-relacional.md |
| 6 | El diccionario de datos coincide con los scripts SQL |Por comprobar | |docs/bbdd/diccionario-datos.md existe (72 líneas, las 6 tablas con sus columnas). Abre bbdd/sql/01-esquema.sql y compara que tengan las mismas tablas y columnas. |
| 7 | Puedo reconstruir la base de datos con la guía |Sí | |docs/bbdd/README.md: guía de 4 pasos (crear BD euskalencounter, ejecutar 01-esquema.sql, 02-datos-prueba.sql, comprobar con SHOW TABLES;). Tiene una tabla "Probado por" con una prueba de Oier del 2026-11-30 sin errores. |
| 8 | Encuentro el mapa de la web y la finalidad de cada página |Por comprobar | | |
| 9 | Sé dónde cambiar los estilos principales |Parcial | |decisiones-tecnicas.md (DT-02) dice que todos los estilos están en un único estilos.css. Falta confirmar la ruta exacta (mira la carpeta web/ o docs/web/README.md). |
| 10 | Entiendo al menos una decisión técnica y su alternativa |Sí | |docs/decisiones-tecnicas.md: tres decisiones (DT-01, DT-02, DT-03), cada una con su alternativa. Tiene faltas de ortografía, pero no afecta. |
| 11 | Los pendientes están clasificados y localizados |Por comprobar | |No he podido abrir docs/pendientes.md. Mira si los pendientes están clasificados (por área o prioridad) y dicen dónde están (archivo/línea). |
| 12 | El historial Git muestra ramas, revisiones y tags de entrega |Por comprobar | |La página principal muestra 36 commits en master y ninguna release. Entra en la pestaña Branches y en Tags del repo: si hay ramas y tags de entrega, Sí; si no, Parcial o No. |

## Deficiencias detectadas (de más a menos grave)

| # | Deficiencia | Dónde | Gravedad | Corregida en (lo rellena el equipo auditado) |
| --- | --- | --- | --- | --- |
| 1 | <Qué falla y por qué impide entender o recuperar el proyecto> | <ruta> | <Grave / Media / Leve> | <commit> |
| 2 | | | | |

## Lo mejor de esta documentación

<Una cosa que copiaríais para vuestro repositorio.>
