# Microkernel Pipelines — Package Delivery Calculator

Package delivery cost calculator combining **Microkernel** and **Pipeline** architecture patterns. The Microkernel provides a pluggable core for processing rules while the Pipeline chains data transformations across sequential stages. Supports HTML and JSON output formats.

---

## Architecture

```
INPUT ──▶ [Stage 1] ──▶ [Stage 2] ──▶ [Stage N] ──▶ OUTPUT
                   Microkernel-pipelines
                          ▲
               ┌──────────┴──────────┐
          Microkernel-core
               ▲
      ┌────────┴────────┐
 html-plugin       json-plugin
```

---

## Modules

| Module | Responsibility |
|---|---|
| `Microkernel-core` | Central kernel with layered architecture (app, business, plugin, presentation) |
| `Microkernel-common` | Shared interfaces and DTOs used across modules |
| `Microkernel-pipelines` | Pipeline orchestration and stage chaining |
| `Microkernel-html-plugin` | Renders delivery results as HTML |
| `Microkernel-json-plugin` | Renders delivery results as JSON |

---

## Patterns Applied

| Pattern | Implementation |
|---|---|
| **Microkernel** | Stable core with independently loadable output format plugins |
| **Pipeline** | Sequential processing of package delivery data through transformation stages |

---

## Stack

| Technology | Version |
|---|---|
| Java | 17 |
| Maven | 3.x |

---

## How to Run

```bash
mvn clean install
cd Microkernel-core
mvn exec:java
```

---

## Course

Project developed for the **Software Engineering 2** course · Universidad del Cauca
