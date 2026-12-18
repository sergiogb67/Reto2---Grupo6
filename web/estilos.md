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