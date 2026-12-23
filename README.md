# Plataforma de Prospección y Validación de Soluciones Logísticas
**Este es nuestro proyecto Disciplinar para otorgar una respuesta tecnologica a emprendedor que entrega Soluciones Tecnologicas a empresas.**


![Flowable](https://img.shields.io/badge/Flowable-Enterprise%20%2F%20OSS%207.2-FF5722?style=for-the-badge&logo=flowable&logoColor=white)
![BPMN 2.0](https://img.shields.io/badge/BPMN-2.0-0052CC?style=for-the-badge)
![Java](https://img.shields.io/badge/Java-Web%20Services-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![SQL](https://img.shields.io/badge/Base%20de%20Datos-SQL-4479A1?style=for-the-badge&logo=postgresql&logoColor=white)
![GitHub](https://img.shields.io/badge/GitHub-Monorepo-181717?style=for-the-badge&logo=github&logoColor=white)

---

## Tabla de Contenidos
1. [Descripción](#descripción)
2. [Estado del proyecto](#estado-del-proyecto)
3. [Evolución por Entregas](#evolución-por-entregas)
4. [Procesos Clave del Negocio (BPMN)](#procesos-clave-del-negocio-bpmn)
5. [Flujo de Integración](#flujo-de-integración)
6. [Stack Tecnológico](#stack-tecnológico)
7. [Estructura del Proyecto](#estructura-del-proyecto)
8. [Versionamiento y Tags](#versionamiento-y-tags)
9. [Integrantes (Grupo 6)](#integrantes-grupo-6)
10. [Objetivo](#objetivo)

---

## Descripción
Este proyecto nace para apoyar a un emprendimiento de Ingeniería en Logística en la ciudad de **Talca**, enfocado en pequeñas empresas que buscan optimizar sus procesos operacionales (inventario, almacenamiento, transporte, distribución, pedidos y coordinación con proveedores).

Antes de desarrollar un producto comercial definitivo, la plataforma permite **formalizar y centralizar la prospección de empresas, el descubrimiento de necesidades y la validación de oportunidades mediante pruebas piloto**, reemplazando el seguimiento informal y disperso.

---

## Estado del proyecto
Este `README.md` refleja el avance actual del proyecto correspondiente a la **Entrega 1** (actualizado el 23 de diciembre de 2026).

| Módulo / Artefacto | Estado | Observaciones |
| :--- | :--- | :--- |
| **Repositorio Monorepo GitHub** | En progreso | Estructura base y carpeta `BPMN/` creadas |
| **Modelo BPMN AS-IS (`BPMN/AS-IS.bpmn`)** | ✅ Implementado | Modela la situación actual informal sin sistema centralizado |
| **Modelo BPMN TO-BE (`BPMN/TO-BE.bpmn`)** | En desarrollo | Proceso mejorado con formularios y tarea de servicio |
| **Prototipo Flowable Enterprise + Forms** | Pendiente | Validación inicial ejecutable en *Work Sandbox* |
| **Web Service Java + External Worker** | Pendiente | Primer servicio REST/SOAP integrado al proceso |
| **Base de Datos SQL** | Planificado | Persistencia de prospectos, contactos y resultados de pilotos |
| **Diagrama de Arquitectura (`Arquitectura/`)** | Pendiente | Archivo fuente editable y vista general |
| **Actas y Videos (`Actas/`, `Videos/`)** | Pendiente | Video emprendedor(a) y video técnico para el docente |

---

## Evolución por Entregas
* **Entrega 1 (Actual):** Diagnóstico del caso, modelos `AS-IS` y `TO-BE`, prototipo ejecutable en **Flowable Enterprise** con **Flowable Forms**, primer **Web Service Java** y su **External Worker**.
* **Entrega 2 en adelante (Planificado):** Migración a **Flowable Engine OSS 7.2**, reemplazo de Flowable Forms por una interfaz propia y conexión completa a la base de datos SQL.

---

## Procesos Clave del Negocio (BPMN)

### 1. Prospección de Empresas y Descubrimiento de Necesidades
* Registro formal de empresas prospecto y personas de contacto.
* Gestión de acercamientos, respuestas y coordinación de entrevistas.
* Documentación de problemas logísticos detectados y evaluación inicial de viabilidad.

### 2. Gestión y Validación de Oportunidades y Empresas Piloto
* Evaluación de necesidades para determinar si existe una oportunidad real.
* Registro de propuestas de solución y coordinación de pruebas piloto.
* Seguimiento de resultados para decidir si se continúa, se ajusta o se cierra la oportunidad.

---

## Flujo de Integración
```text
Usuario / Emprendedor (Flowable Forms / Interfaz)
        │
        ▼
  Motor de Procesos Flowable (BPMN TO-BE)
        │
        ▼
  External Worker (Tópico específico del caso)
        │
        ▼
  Web Service Java (REST / SOAP)
        │
        ▼
  Base de Datos SQL (Persistencia)
  ```
---

## Stack Tecnológico

| Componente | Tecnología |
| :--- | :--- |
| **Motor de Procesos (BPM)** | Flowable Enterprise (Entrega 1) / Flowable OSS 7.2 (Entregas siguientes) |
| **Modelado de Procesos** | BPMN 2.0 (archivos `.bpmn` editables) |
| **Formularios (Prototipo)** | Flowable Forms |
| **Web Services** | Java (REST / SOAP) |
| **Integración** | External Workers |
| **Base de Datos** | SQL |
| **Control de Versiones** | Git + GitHub (Monorepo) |
---
## **Grupo 6 — Servicio disciplinar: Integración de Plataformas*
Integrantes (Grupo 6)
Efraín Padilla Pozo — Modelado BPMN (AS-IS / TO-BE) y configuración en Flowable.
Benjamin Prieto Vallina  — Web Service Java y External Worker.
David Meza Jara — Base de datos SQL y documentación.
Sebastian Nicolas Cerda Valenzuela - Videos Emprendedor y Docente.

---

## Estructura del Proyecto
```text
Repositorio-Grupo-6-Integraci-n-de-Plataformas/
├── Actas/           # Actas semanales de reunión del equipo (Markdown)
├── Arquitectura/    # Diagrama de arquitectura actualizado y fuente editable
├── BPMN/            # Modelos editables AS-IS.bpmn y TO-BE.bpmn
├── Proyecto-1/      # Código fuente Web Service Java y External Worker
├── Proyecto-2/      # (Próximas entregas)
├── Proyecto-3/      # (Próximas entregas)
├── Videos/          # Enlaces a videos de emprendedor(a) y docente por entrega
└── README.md        # Documentación principal del repositorio

