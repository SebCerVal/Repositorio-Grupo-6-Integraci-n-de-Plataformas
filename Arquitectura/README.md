# Arquitectura — Entrega 1 (Grupo 6)

![Arquitectura: Plataforma de Prospección y Validación de Soluciones Logísticas](Arquitectura_%20Plataforma%20de%20Prospección.png)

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
