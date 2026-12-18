# Pendientes, errores conocidos y mejoras

<!-- LAB 05: reunid aquí los TODO de Eclipse (vista Tasks), lo que falta en la
     base de datos y los errores del validador web. -->

**Tipos:** *Pendiente* = falta por hacer · *Error conocido* = existe y falla · *Mejora* = funciona, pero podría ir mejor.

| ID   | Tipo           | Módulo       | Ubicación                     | Descripción                                                                                                                         | Prioridad |
| ---- | -------------- | ------------ | ----------------------------- | ----------------------------------------------------------------------------------------------------------------------------------- | --------- |
| P-01 | Pendiente      | Programación | `programacion/src/reto/`      | Completar la conexión JDBC entre las clases Java (`Usuario.java`, `Mision.java`, `Reto.java`) y la base de datos `gestion_rescates` | Alta      |
| P-02 | Pendiente      | BBDD         | `docs/bbdd/README.md`         | Completar el apartado «Probado por» con el nombre del compañero que valide los scripts SQL                                          | Baja      |
| P-03 | Pendiente      | Web          | `docs/web/`                   | Mover o duplicar `estilos.md` y `estructura.md` dentro de `docs/web/` para que estén junto al resto de documentación                | Media     |
| E-01 | Error conocido | Web          | `web/css/RETO.css` (línea 78) | Falta la unidad `px` en la media query `@media (min-width: 769px) and (max-width: 1024)` (debe ser `1024px`)                        | Alta      |
| M-01 | Mejora         | Web          | `BocetoReto.html` (línea 2)   | Cambiar el atributo `lang="en"` por `lang="es"` al estar el contenido en castellano                                                 | Baja      |
| M-02 | Mejora         | Web          | `BocetoReto.html`             | Evitar espacios y tildes en nombres de archivo/carpeta enlazados (`Las Misiones.html`, `Contáctanos.html`, `Karpeta berria/`)       | Media     |