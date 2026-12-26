# ⚓ Batalla Naval

Aplicación web de Batalla Naval, jugador contra máquina, con **tres tácticas de juego intercambiables** y **vistas que se actualizan en tiempo real** en todos los navegadores conectados.

![Java 21](https://img.shields.io/badge/Java-21-orange) ![Spring Boot 4.1](https://img.shields.io/badge/Spring_Boot-4.1-6DB33F) ![JavaScript](https://img.shields.io/badge/JavaScript-vanilla-F7DF1E)

> *Web-based Battleship game (player vs. computer) built with Java 21 and Spring Boot, featuring three interchangeable rule-based opponent strategies and real-time updates via Server-Sent Events. Documentation in Spanish.*

![Combate en curso](docs/combate.png)

| Sala de operaciones | Despliegue de la flota |
|---|---|
| ![Sala de operaciones](docs/sala.png) | ![Despliegue de la flota](docs/despliegue.png) |
| Estado de cada batalla y estadísticas | Ubicación de barcos con validación de reglas |

## Arquitectura

El servidor concentra la lógica y le indica a la vista qué mostrar mediante comandos. El navegador solo los representa (MVP con *Passive View*).

```mermaid
flowchart LR
    V["Vistas<br/>HTML + JavaScript"] -- "POST" --> P["Presentadores<br/>Spring REST"]
    P -- "comandos JSON" --> V
    P --> F["Fachada"]
    P --> B["Batalla"]
    F --> S["SistemaBatalla"]
    S --> B
    B -. "eventos (Observador)" .-> P
    P -. "Server-Sent Events" .-> V
```

El paquete `modelo` no depende de Spring: las reglas del juego se pueden ejecutar y probar sin levantar el servidor.

### Decisiones de diseño

| Problema | Solución | Código |
|---|---|---|
| La máquina debe poder jugar de distintas formas | **Strategy:** cada táctica decide su próximo disparo | [`Tactica`](src/main/java/ort/da/obligatorio/modelo/Tactica.java) |
| Las acciones permitidas dependen de la etapa de la batalla | **State:** cada estado acepta o rechaza la acción | [`EstadoBatalla`](src/main/java/ort/da/obligatorio/modelo/EstadoBatalla.java) |
| Varias vistas deben reflejar el mismo cambio | **Observer + SSE:** el modelo notifica y el presentador envía la actualización | [`Observable`](src/main/java/ort/da/obligatorio/observador/Observable.java), [`ConexionNavegador`](src/main/java/ort/da/obligatorio/presentador/ConexionNavegador.java) |
| Los presentadores necesitan un único acceso al sistema | **Facade** | [`Fachada`](src/main/java/ort/da/obligatorio/modelo/Fachada.java) |
| Los errores de reglas deben llegar claros al usuario | Excepción de dominio con manejo centralizado | [`ManejadorGlobalExcepciones`](src/main/java/ort/da/obligatorio/config/ManejadorGlobalExcepciones.java) |

**Tácticas:** [Secuencial](src/main/java/ort/da/obligatorio/modelo/Secuencial.java) (fila por fila), [Espiral](src/main/java/ort/da/obligatorio/modelo/Espiral.java) (del centro hacia afuera) y [Caza y ataque](src/main/java/ort/da/obligatorio/modelo/CazaAtaque.java) (dispara al azar hasta impactar y luego persigue al barco).

## Cómo ejecutarlo

Requiere **JDK 21**. Maven se descarga solo mediante el wrapper.

```bash
git clone https://github.com/nyah-R/BattleshipGame.git
cd BattleshipGame

# Windows
.\mvnw.cmd spring-boot:run

# Linux / macOS
sh mvnw spring-boot:run
```

Abrir <http://localhost:8080>. La aplicación inicia con batallas de ejemplo en distintas etapas.

## Alcance

- Los resultados y las estadísticas se expresan **desde el punto de vista de la máquina**: "Ganada" significa que ganó la máquina.
- Los datos se guardan en memoria y se reinician con la aplicación.
- No incluye autenticación: todos los usuarios comparten las mismas batallas.

## Autoría

Proyecto académico de **Nyah Rüting** y **Yasy Rodríguez** para Diseño de Aplicaciones con Desarrollo Generativo, Universidad ORT Uruguay (2026).

Los componentes `BattleShipBoard.js` y `CommandDispatcher.js` fueron provistos por el curso.
