# Arquitectura — Entrega 1 (Grupo 6)

Vista general de la solución de prospección y seguimiento de empresas en Talca, conectando el modelo de procesos BPMN con los componentes de `Proyecto-1`.

## Diagrama de componentes (TO-BE)

```text
Flowable (BPMN/TO-BE.bpmn)
        |
        v (polling / tópicos)
worker-prospeccion (Java / Spring Boot)
        |
        +--> POST /api/empresas        --> servicio-prospeccion (:8081)
        +--> POST /api/oportunidades   --> previsto (servicios-previstos.md)
        +--> POST /api/pilotos         --> previsto (servicios-previstos.md)