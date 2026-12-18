# Decisiones técnicas

<!-- LAB 05: tres decisiones, mejor de módulos distintos. Cada una con al menos
     una alternativa real descartada. -->

## DT-01. Tabla intermedia para voluntarios y rutas de rescate

- **Módulo:** Bases de Datos
- **Fecha:** 2026-12-18
- **Contexto:** un mismo voluntario puede participar en varias rutas de rescate y cada ruta cuenta con varios voluntarios asignados.
- **Alternativas consideradas:**
  1. Guardar la lista de IDs de voluntarios en una columna de texto dentro de la tabla `ruta`. Descartada: rompe la primera forma normal (1FN), no permite claves foráneas (`FOREIGN KEY`) ni facilita las consultas o borrados.
  2. Crear la tabla intermedia `voluntario_ruta` con claves foráneas hacia `voluntario` y `ruta` (`ON DELETE CASCADE` / `RESTRICT`).
- **Decisión:** opción 2.
- **Consecuencias:** la base de datos `gestion_rescates` mantiene la integridad referencial y evita datos duplicados, aunque las consultas que relacionen voluntarios y rutas requieren un `JOIN`.

## DT-02. Hoja de estilos CSS única compartida con Media Queries

- **Módulo:** Lenguajes de Marcas
- **Fecha:** 2026-12-18
- **Contexto:** la web de Aita Mari tiene varias páginas HTML enlazadas (`inicio.html`, `Las Misiones.html`, `Info.html`, `Servicios.html`, `Contáctanos.html`, `DonarAhora.html`, `InfoAqui1-3.html`) que deben mantener el mismo aspecto visual.
- **Alternativas consideradas:**
  1. Escribir estilos en línea (`style="..."`) o crear un archivo `.css` distinto para cada página HTML. Descartada: duplica código y obliga a editar muchos archivos para cambiar un color o diseño.
  2. Usar un único archivo `RETO.css` enlazado en el `<head>` de todas las páginas, adaptando el diseño a móvil (`max-width: 768px`) y tablet/escritorio (`min-width: 769px` y `max-width: 1024px`) mediante `@media`.
- **Decisión:** opción 2.
- **Consecuencias:** el mantenimiento visual es mucho más rápido y todas las páginas comparten coherencia de diseño; como contrapartida, hay que cuidar los nombres de clase (`.opciones`, `.Noticia`, `.titulo`) para no sobrescribir estilos sin querer.

## DT-03. Separación de entidades Java en clases independientes

- **Módulo:** Programación
- **Fecha:** 2026-12-18
- **Contexto:** el módulo Java (`programacion/src/reto/`) necesita representar y gestionar distintos elementos del proyecto (usuarios, misiones y retos).
- **Alternativas consideradas:**
  1. Agrupar todas las variables y la lógica en una única clase principal. Descartada: dificulta la lectura, el reparto del trabajo en grupo y el mantenimiento del código.
  2. Separar el dominio en clases independientes (`Usuario.java`, `Mision.java`, `Reto.java`) dentro del paquete `reto`.
- **Decisión:** opción 2.
- **Consecuencias:** el código queda mejor organizado siguiendo Programación Orientada a Objetos (POO) y resulta más fácil de ampliar o conectar más adelante con MySQL mediante JDBC.
