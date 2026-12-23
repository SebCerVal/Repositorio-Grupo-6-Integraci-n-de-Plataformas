# Web services implementados y previstos

## Implementados en la Entrega 1

| Operación | Propósito | Método y ruta | Entrada | Salida | Actividad del TO-BE |
|---|---|---|---|---|---|
| Registrar empresa | Guardar el prospecto y evitar duplicados | `POST /api/empresas` | nombre, RUT, rubro, ciudad, contacto | empresa con id y estado | Registrar Prospecto en BD |
| Evaluar oportunidad | Calcular la viabilidad de una necesidad y registrarla | `POST /api/oportunidades` | empresa, necesidad, área, impacto, urgencia, factibilidad | oportunidad con puntaje y viabilidad | Evaluar y registrar oportunidad en sistema |
| Registrar resultado de piloto | Guardar el resultado y si respondió a la necesidad | `POST /api/pilotos` | oportunidad, resultado, si responde | piloto con su validación | Guardar resultado de Piloto en BD |
| Consultar empresa | Ver una empresa | `GET /api/empresas/{id}` | id | empresa | Consulta de apoyo |
| Listar registros | Ver lo registrado | `GET /api/empresas`, `/api/oportunidades`, `/api/pilotos` | ninguna | lista | Consulta de apoyo |

## Previstos para las siguientes entregas

| Operación | Propósito | Método y ruta | Entrada | Salida | Actividad del TO-BE |
|---|---|---|---|---|---|
| Registrar entrevista | Conservar el detalle de la reunión | `POST /api/empresas/{id}/entrevistas` | fecha, participantes, notas | entrevista | Registrar Entrevista y necesidad detectada |
| Descartar prospecto | Guardar el motivo del descarte | `PATCH /api/empresas/{id}/estado` | estado, motivo | empresa actualizada | Registro de no viabilidad |
| Registrar propuesta | Guardar la solución y sus condiciones | `POST /api/oportunidades/{id}/propuestas` | solución, características, condiciones | propuesta con versión | Preparacion de propuesta y coordinacion |
| Modificar propuesta | Crear una versión nueva tras el piloto | `POST /api/propuestas/{id}/versiones` | cambios, motivo | propuesta con versión | Modificacion de propuesta |
| Consultar historial | Ver todo lo ocurrido con una empresa | `GET /api/empresas/{id}/historial` | id | lista de eventos | Consulta de apoyo |
