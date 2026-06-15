# Architecture & Design Patterns

Java projects applying software architecture styles and GoF design patterns. Each project targets a distinct architectural concern.

## Projects

### [`behavioral-patterns-clinic/`](./behavioral-patterns-clinic)
Clinic management system implementing **six GoF behavioral patterns**: Strategy, Observer, Command, Iterator, Template Method, and Chain of Responsibility. Includes comprehensive unit testing.

### [`gof-builder-pattern/`](./gof-builder-pattern)
Focused implementation of the **Builder pattern** for constructing complex medical appointment objects step by step, separating construction from representation.

### [`layered-architecture-medical/`](./layered-architecture-medical)
Medical application built with a clean **layered architecture** (Presentation → Business → Persistence). Uses Java 21 and JUnit 5 for layer-isolation testing.

### [`microkernel-package-shipping/`](./microkernel-package-shipping)
Package shipping cost calculator using the **Microkernel architecture**: a minimal core with independently loadable plugin modules per country.

### [`piedrazul-microkernel-pipelines/`](./piedrazul-microkernel-pipelines)
Package delivery calculator combining **Microkernel + Pipeline** architectural patterns. Each pipeline stage transforms the delivery data before the core processes it.

## Tech Stack

- Language: Java
- Build: Maven
- Testing: JUnit 5
- Patterns: GoF (Behavioral), Microkernel, Pipeline, Layered Architecture
