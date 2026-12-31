# Arquitectura — Entrega 1 (Grupo 6)

![Arquitectura: Plataforma de Prospección y Validación de Soluciones Logísticas](modelo-integracion-to-be.png)

Vista general de la solución de prospección y seguimiento de empresas en Talca, conectando el modelo de procesos BPMN con los componentes de `Proyecto-1` (estado al 23 de diciembre de 2026).

## Diagrama de componentes (TO-BE)

```text
Emprendedor ---> Flowable Enterprise
                   ├── Formularios (Flowable Forms) [pendiente / planificado]
                   └── Proceso TO-BE [en progreso]
                           |
                           |  HTTPS / REST (pide trabajo y devuelve resultado)
                           v
                 worker-prospeccion (Java) [en progreso]
                           |
                           |  HTTP / JSON (solicitud y respuesta)
                           v
                 servicio-prospeccion (:8081) [implementado]
                   ├── POST /api/empresas
                   ├── POST /api/oportunidades   --> previsto (servicios-previstos.md)
                   └── POST /api/pilotos         --> previsto (servicios-previstos.md)
                           |
                           |  [planificado]
                           v
                 Base de datos SQL (hoy: datos en memoria) [pendiente / planificado]

Emprendedor -. [planificado] .-> Interfaz web propia (Entrega 2: reemplaza formularios)
```

## Estado de componentes según el diagrama

| # | Componente | Tipo / Detalle | Estado |
|---|---|---|---|
| 1 | `servicio-prospeccion` | Web service REST (Java) · Empresas, oportunidades y pilotos · Puerto `8081` | Implementado |
| 2 | `worker-prospeccion` | External worker (Java) · Lleva los datos y trae la respuesta | En progreso |
| 3 | Emprendedor | Actor · Usa la plataforma | Actor / Referencia |
| 4 | Formularios | Flowable Forms (dentro de Flowable Enterprise) | Pendiente o planificado |
| 5 | Proceso TO-BE | Lleva el orden de los pasos (`BPMN/TO-BE.bpmn`) | En progreso |
| 6 | Base de datos SQL | Hoy: datos en memoria | Pendiente o planificado |
| 7 | Interfaz web propia | Entrega 2: reemplaza los formularios | Pendiente o planificado |

## Observaciones y brechas declaradas

- **Persistencia:** el diagrama fija **Base de datos SQL** como planificado (con datos en memoria hoy), lo que mantiene abierta la discrepancia con la propuesta de MongoDB comentada por David y la falta de respaldos/esquema en el repositorio.
- **Integración E2E:** la comunicación bidireccional entre Flowable Enterprise, `worker-prospeccion` y `servicio-prospeccion` está en progreso/validación aislada.
- **Gobernanza y calendario:** el cierre de la Entrega 1 cayó en fechas festivas respecto a los plazos internos del acta del 15/12/2026 (control 22/12 y cierre 28/12), por lo que quedan pendientes de regularizar las firmas y la recalendarización formal.
- **Evolución de plataforma:** se valida la base en Flowable Enterprise para Entrega 1 y se proyecta la migración a Flowable OSS con interfaz web propia desde Entrega 2.

## Incógnitas abiertas para validar con el emprendedor

- **Reglas de negocio y viabilidad:** confirmar el umbral de viabilidad (promedio mayor o igual a 3 entre impacto, urgencia y factibilidad) y criterios de avance de oportunidades a pilotos.
- **Prioridades y alertas:** si una oportunidad no es viable o un cliente queda sin respuesta, ¿prefieren descartarla automáticamente o dejarla en seguimiento futuro?
- **Datos y persistencia real:** definir qué historial, auditoría y respaldos necesita conservar en base de datos para unificar el criterio técnico de cara a Entrega 2.
- **Formularios e interfaz web:** levantar los campos obligatorios, estados de seguimiento y reportes que necesita ver antes de reemplazar los formularios de Flowable.
