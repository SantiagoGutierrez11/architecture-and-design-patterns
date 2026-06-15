# Microkernel Package Shipping

Package shipping cost calculator built with **Microkernel architecture**. The system defines a stable core that orchestrates country-specific plugins, allowing new shipping rules to be added without modifying the central kernel.

---

## Architecture

```
┌──────────────────────────────────────────┐
│             Microkernel Core             │
│  app · business · plugin · presentation  │
└──────────────┬───────────────────────────┘
               │ registers / invokes
    ┌──────────┼──────────────────┐
    ▼          ▼                  ▼
Colombia    Argentina           Mexico
Plugin       Plugin             Plugin
```

---

## Modules

| Module | Responsibility |
|---|---|
| `Microkernel-core` | Central kernel: plugin registry, request routing and layered architecture |
| `Microkernel-common` | Shared DTOs, interfaces and utilities |
| `Microkernel-colombia-plugin` | Colombian shipping rules and carrier rates |
| `Microkernel-argentina-plugin` | Argentine shipping rules and carrier rates |
| `Microkernel-mexico-plugin` | Mexican shipping rules and carrier rates |

---

## Core Layers

| Layer | Package | Responsibility |
|---|---|---|
| Application | `app` | Entry point and use case orchestration |
| Business | `business` | Shipping cost calculation logic |
| Plugin | `plugin` | Plugin registry and dynamic loading |
| Presentation | `presentation` | User interaction and output display |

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

## Adding a New Country Plugin

1. Create a new Maven module following the structure of any existing plugin
2. Implement the plugin interface defined in `Microkernel-common`
3. Register the plugin in the core kernel configuration

---

## Course

Project developed for the **Software Engineering 2** course · Universidad del Cauca
