# Plataforma de Prospección y Validación de Soluciones Logísticas

Este es nuestro proyecto disciplinar para otorgar una respuesta tecnológica a un emprendedor que entrega soluciones tecnológicas a empresas.

![Flowable](https://img.shields.io/badge/Flowable-BPMN%202.0-blue)
![Java](https://img.shields.io/badge/Backend-Java-orange)
![SQL](https://img.shields.io/badge/Database-SQL-lightgrey)
![GitHub](https://img.shields.io/badge/Monorepo-GitHub-black)

## Tabla de Contenidos
1. [Descripción](#descripción)
2. [Objetivo](#objetivo)
3. [Estado del proyecto](#estado-del-proyecto)
4. [Evolución por Entregas](#evolución-por-entregas)
5. [Procesos Clave del Negocio (BPMN)](#procesos-clave-del-negocio-bpmn)
6. [Flujo de Integración](#flujo-de-integración)
7. [Stack Tecnológico](#stack-tecnológico)
8. [Estructura del Proyecto](#estructura-del-proyecto)
9. [Versionamiento y Tags](#versionamiento-y-tags)
10. [Integrantes (Grupo 6)](#integrantes-grupo-6)

---

## Descripción
Este proyecto nace para apoyar a un emprendimiento de Ingeniería en Logística en la ciudad de Talca, enfocado en pequeñas empresas que buscan optimizar sus procesos operacionales (inventario, almacenamiento, transporte, distribución, pedidos y coordinación con proveedores).

Antes de desarrollar un producto comercial definitivo, la plataforma permite formalizar y centralizar la prospección de empresas, el descubrimiento de necesidades y la validación de oportunidades mediante pruebas piloto, reemplazando el seguimiento informal y disperso.

## Objetivo
**Objetivo General:**  
Diseñar e implementar una plataforma de integración basada en procesos de negocio (BPM) que formalice, centralice y automatice la prospección de empresas, el levantamiento de necesidades logísticas y la validación de pruebas piloto para el emprendimiento en Talca.

**Objetivos Específicos:**
- Modelar el estado actual informal (`AS-IS`) y la propuesta optimizada (`TO-BE`) utilizando el estándar BPMN 2.0.
- Orquestar los flujos de trabajo y formularios mediante **Flowable** (iniciando en Enterprise Sandbox y migrando luego a OSS 7.2).
- Integrar servicios web desarrollados en **Java** a través de *External Workers* para automatizar tareas y persistir los datos en **SQL**.
- Estandarizar el seguimiento de oportunidades para facilitar la toma de decisiones sobre qué soluciones escalar a producto comercial.

## Estado del proyecto
Este `README.md` refleja el avance actual del proyecto correspondiente a la **Entrega 1** (actualizado el 23 de diciembre de 2026).

| Módulo / Artefacto | Estado | Observaciones |
| :--- | :--- | :--- |
| Repositorio Monorepo GitHub | En progreso | Estructura base y carpeta `BPMN/` creadas |
| Modelo BPMN AS-IS (`BPMN/AS-IS.bpmn`) | ✅ Implementado | Modela la situación actual informal sin sistema centralizado |
| Modelo BPMN TO-BE (`BPMN/TO-BE.bpmn`) | En desarrollo | Proceso mejorado con formularios y tarea de servicio |
| Prototipo Flowable Enterprise + Forms | Pendiente | Validación inicial ejecutable en Work Sandbox |
| Web Service Java + External Worker (`Proyecto-1/`) | En progreso | Servicio y worker implementados y probados por separado; falta la integración con Flowable |
| Base de Datos SQL | Planificado | Persistencia de prospectos, contactos y resultados de pilotos |
| Diagrama de Arquitectura (`Arquitectura/`) | Pendiente | Archivo fuente editable y vista general |
| Actas y Videos (`Actas/`, `Videos/`) | Pendiente | Video emprendedor(a) y video técnico para el docente |

## Evolución por Entregas
- **Entrega 1 (Actual):** Diagnóstico del caso, modelos `AS-IS` y `TO-BE`, prototipo ejecutable en Flowable Enterprise con Flowable Forms, primer Web Service Java y su External Worker.
- **Entrega 2 en adelante (Planificado):** Migración a Flowable Engine OSS 7.2, reemplazo de Flowable Forms por una interfaz propia y conexión completa a la base de datos SQL.

## Procesos Clave del Negocio (BPMN)

### 1. Prospección de Empresas y Descubrimiento de Necesidades
- Registro formal de empresas prospecto y personas de contacto.
- Gestión de acercamientos, respuestas y coordinación de entrevistas.
- Documentación de problemas logísticos detectados y evaluación inicial de viabilidad.

### 2. Gestión y Validación de Oportunidades y Empresas Piloto
- Evaluación de necesidades para determinar si existe una oportunidad real.
- Registro de propuestas de solución y coordinación de pruebas piloto.
- Seguimiento de resultados para decidir si se continúa, se ajusta o se cierra la oportunidad.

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

## Stack Tecnológico
| Componente | Tecnología |
| :--- | :--- |
| Motor de Procesos (BPM) | Flowable Enterprise (Entrega 1) / Flowable OSS 7.2 (Entregas siguientes) |
| Modelado de Procesos | BPMN 2.0 (archivos `.bpmn` editables) |
| Formularios (Prototipo) | Flowable Forms |
| Web Services | Java (REST / SOAP) |
| Integración | External Workers |
| Base de Datos | SQL |
| Control de Versiones | Git + GitHub (Monorepo) |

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
```

## Versionamiento y Tags
Este repositorio utiliza un esquema de etiquetas (*tags*) en Git para congelar y respaldar cada hito oficial del semestre:

- `v1.0.0-entrega-1` *(En progreso)*: Modelos BPMN (`AS-IS` y `TO-BE`), prototipo en Flowable Enterprise + Forms y primer Web Service Java.
- `v2.0.0-entrega-2` *(Planificado)*: Migración a Flowable OSS 7.2 e integración con interfaz propia y base de datos SQL.
- `v3.0.0-entrega-final` *(Planificado)*: Versión consolidada con documentación, arquitectura y videos finales.

Para crear y subir un tag al finalizar una entrega:
```bash
git tag -a v1.0.0-entrega-1 -m "Cierre Entrega 1"
git push origin v1.0.0-entrega-1
```

## Integrantes (Grupo 6)
*Servicio disciplinar: Integración de Plataformas*

| Integrante | Rol / Responsabilidades |
| :--- | :--- |
| **Efraín Padilla Pozo** | Modelado BPMN (`AS-IS` / `TO-BE`) y configuración en Flowable |
| **Benjamín Prieto Vallina** | Web Service Java y External Worker |
| **David Meza Jara** | Base de datos SQL y documentación |
| **Sebastián Nicolás Cerda Valenzuela** | Videos Emprendedor y Docente |

