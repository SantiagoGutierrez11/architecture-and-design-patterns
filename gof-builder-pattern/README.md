# GoF Design Patterns in Java

Colección de implementaciones de patrones de diseño del catálogo **Gang of Four** aplicados a contextos de negocio reales. Cada subproyecto es una aplicación autónoma y compilable.

---

## Subproyectos

| Carpeta | Patrones | Descripción |
|---|---|---|
| `builder-pattern/` | Builder | Construcción de pizzas con Director y Builders concretos |
| `notification-system/` | Factory Method + Observer + Decorator | Sistema completo de notificaciones multi-canal |

---

## builder-pattern

Implementación clásica del patrón **Builder** para construir productos con configuraciones variables.

### Estructura

```
PizzaBuilder          (interfaz: contrato del builder)
    ├── HawaiPizzaBuilder     (producto con piña y jamón)
    └── PicantePizzaBuilder   (producto con jalapeño y chorizo)
Cocina                (Director: controla la construcción)
Pizza                 (Producto: resultado final)
ClienteMain           (Cliente: ordena al director)
```

### Cómo ejecutar

```bash
cd builder-pattern
javac *.java
java ClienteMain
```

---

## notification-system

Sistema de notificaciones que combina tres patrones GoF para crear una solución extensible y desacoplada.

### Factory Method — creación de notificaciones por canal

```
NotificationCreator   (creator abstracto)
    ├── EmailCreator          → EmailNotification
    ├── SMSCreator            → SMSNotification
    └── PushCreator           → PushNotification
```

### Decorator — comportamiento adicional en tiempo de ejecución

```
NotificationDecorator (base)
    ├── EncryptionDecorator   → cifra el cuerpo del mensaje
    └── PriorityDecorator     → añade etiqueta [ALTA / MEDIA / BAJA]
```

### Observer — monitoreo del estado del envío

```
NotificationManager   (Subject: gestiona observadores)
    ├── AuditModule           → registra auditoría por envío
    └── StatisticsModule      → acumula contadores por tipo y estado
```

### Estados posibles de una notificación

```
PENDIENTE  →  ENVIADO
           →  FALLIDO
```

### Cómo ejecutar

```bash
cd notification-system
mvn compile exec:java
```

---

## Stack tecnológico

| Tecnología | Versión | Rol |
|---|---|---|
| Java | 17+ | Lenguaje principal |
| Maven | 3.x | Gestor de dependencias (notification-system) |
| Swing | JDK | Interfaz gráfica (notification-system) |

---

## Materia

Proyectos desarrollados en el curso **Ingeniería de Software 2** · Universidad del Cauca
