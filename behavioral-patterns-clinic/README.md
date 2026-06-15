# Behavioral Design Patterns — Clinic Management System

Sistema de gestión de citas médicas que implementa seis patrones de diseño comportamentales del catálogo **Gang of Four**. Desarrollado en Java con PostgreSQL y una interfaz gráfica Swing, incluye una suite completa de pruebas unitarias.

---

## Patrones implementados

| Patrón | Clase principal | Propósito en el sistema |
|---|---|---|
| **State** | `IAppointmentState` | Controla el ciclo de vida completo de una cita |
| **Template Method** | `AppointmentSchedulingTemplate` | Define el algoritmo de agendamiento (manual y urgente) |
| **Decorator** | `AppointmentDecorator` | Añade comportamiento a citas (prioritaria, urgente) |
| **Facade** | `PiedrazulFacade` | Punto de entrada único al sistema |
| **Adapter** | `EmailNotificationAdapter` | Adapta servicios externos de notificación |
| **Factory Method** | `IServiceFactory` | Crea repositorios según el motor de base de datos |

---

## Diagrama de estados de una cita

```
      ┌──────────┐
      │  CREADA  │
      └────┬─────┘
           │
      ┌────▼──────────────────┐
      │ PENDIENTE_CONFIRMACION│
      └────┬──────────────────┘
           │
      ┌────▼──────────┐
      │  CONFIRMADA   │──────────────▶ CANCELADA
      └────┬──────────┘
           │
      ┌────▼──────────┐
      │   ATENDIDA    │
      └────┬──────────┘
           │
      ┌────▼──────────┐     ┌───────────────┐
      │  REAGENDADA   │────▶│  NO_ASISTIO   │
      └───────────────┘     └───────────────┘
```

---

## Stack tecnológico

| Tecnología | Versión | Rol |
|---|---|---|
| Java | 17 | Lenguaje principal |
| PostgreSQL | 14+ | Base de datos relacional |
| Maven | 3.x | Gestor de dependencias |
| JUnit 5 | 5.x | Pruebas unitarias |
| Swing | JDK | Interfaz gráfica de escritorio |

---

## Suite de pruebas

| Clase de prueba | Cobertura |
|---|---|
| `AppointmentFacadeTest` | Flujo principal de agendamiento |
| `DecoratorTest` | Aplicación de decoradores (prioridad, urgencia) |
| `StateTest` | Transiciones entre estados de la cita |
| `DoctorServicetest` | Lógica de negocio del médico |
| `PatientServicetest` | Lógica de negocio del paciente |
| `AvailabilityServicestest` | Validación de disponibilidad en agenda |
| `UserServicetest` | Gestión de usuarios del sistema |
| `ManualAppointmentServicetest` | Agendamiento manual paso a paso |

Ejecutar la suite completa:

```bash
mvn test
```

---

## Configuración de base de datos

Editar las credenciales en `PostgreSQLConnection.java`:

```java
private static final String URL = "jdbc:postgresql://localhost:5432/clinic_db";
private static final String USER = "postgres";
private static final String PASSWORD = "tu_password";
```

Crear la base de datos antes de ejecutar:

```sql
CREATE DATABASE clinic_db;
```

---

## Cómo ejecutar

```bash
mvn compile exec:java
```

---

## Materia

Proyecto desarrollado en el curso **Ingeniería de Software 2** · Universidad del Cauca
