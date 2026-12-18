# Estructura Web y Mapa de Navegación — Aita Mari

## 1. Mapa de Navegación del Sitio

```mermaid
flowchart TD
    Inicio["Página Principal (AITA MARI)"]
    
    subgraph Navegación Principal [Menú nav .opciones]
        P1["Inicio (inicio.html)"]
        P2["Las Misiones (Las Misiones.html)"]
        P3["Información (Info.html)"]
        P4["Servicios (Servicios.html)"]
        P5["Contáctanos (Contáctanos.html)"]
        P6["Donar ahora (DonarAhora.html)"]
    end

    subgraph Artículos [Enlaces en .Noticia]
        I1["Origen (InfoAqui1.html)"]
        I2["Equipo (InfoAqui2.html)"]
        I3["Voluntariado (InfoAqui3.html)"]
    end

    Inicio --> P1
    Inicio --> P2
    Inicio --> P3
    Inicio --> P4
    Inicio --> P5
    Inicio --> P6
    Inicio --> I1
    Inicio --> I2
    Inicio --> I3

    ## 4. Mejoras y Correcciones Aplicadas

* **Corrección de *media query* en `RETO.css` (línea 78):** En `@media (min-width: 769px) and (max-width: 1024)`, faltaba la unidad `px` al final. Se debe escribir `@media (min-width: 769px) and (max-width: 1024px)` para que la regla se aplique correctamente en tablets y pantallas medianas.
* **Idioma del documento HTML:** Se recomienda cambiar `lang="en"` por `lang="es"` en la etiqueta `<html>` de la página principal para mejorar la accesibilidad y el SEO.
* **Nomenclatura de archivos y carpetas:** Conviene evitar espacios y tildes en rutas enlazadas (por ejemplo, `Las Misiones.html` o `Contáctanos.html`) para prevenir errores en servidores web.