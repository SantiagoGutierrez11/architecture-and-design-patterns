# Layered Architecture — Medical Management

Aplicación Java que implementa una arquitectura en capas estrictamente definida para la gestión de médicos. Desarrollada sin frameworks web, con énfasis en la separación de responsabilidades, pruebas unitarias con JUnit 5 y persistencia con H2.

---

## Arquitectura en capas

```
┌──────────────────────────────────────┐
│           presentation/              │
│   MedicoFrame (interfaz Swing)       │
└──────────────────┬───────────────────┘
                   │ usa
┌──────────────────▼───────────────────┐
│             service/                 │
│   MedicoService (lógica de negocio)  │
└──────────────────┬───────────────────┘
                   │ depende de
┌──────────────────▼───────────────────┐
│             domain/                  │
│   Medico, TipoMedico                 │
│   IMedicoRepository (contrato)       │
└──────────────────┬───────────────────┘
                   │ implementado por
┌──────────────────▼───────────────────┐
│          infrastructure/             │
│   MedicoRepository (H2)              │
│   H2Connection                       │
└──────────────────────────────────────┘
```

La capa de dominio no tiene dependencias externas. La capa de infraestructura implementa los contratos definidos en el dominio.

---

## Stack tecnológico

| Tecnología | Versión | Rol |
|---|---|---|
| Java | 21 | Lenguaje principal |
| H2 Database | 2.2.224 | Base de datos embebida |
| JUnit Jupiter | 5.10.3 | Pruebas unitarias |
| Maven | 3.x | Gestor de dependencias |
| Swing | JDK | Interfaz gráfica de escritorio |

---

## Cómo ejecutar

```bash
mvn compile exec:java
```

---

## Pruebas

```bash
mvn test
```

Las pruebas en `MedicoServiceTest` validan la lógica de negocio de forma aislada de la capa de infraestructura.

---

## Materia

Proyecto desarrollado en el curso **Ingeniería de Software 2** · Universidad del Cauca
