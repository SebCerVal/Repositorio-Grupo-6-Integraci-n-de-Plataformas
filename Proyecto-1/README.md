# Proyecto-1: web service Java y external worker

```
Flowable (TO-BE) -> worker-prospeccion -> servicio-prospeccion
        ^                  |
        +---- resultado ---+
```

| Carpeta | Responsabilidad |
|---|---|
| `servicio-prospeccion` | Web service REST. Registra empresas, evalúa oportunidades y guarda resultados de pilotos. No conoce Flowable. |
| `worker-prospeccion` | External worker. Pide trabajo a Flowable, llama al servicio y devuelve el resultado al proceso. |

## Relación con BPMN/TO-BE.bpmn

| Tarea del proceso | Tópico | Web service |
|---|---|---|
| Registrar Prospecto en BD | `registrar-prospecto` | `POST /api/empresas` |
| Evaluar y registrar oportunidad en sistema | `evaluar-oportunidad` | `POST /api/oportunidades` |
| Guardar resultado de Piloto en BD | `guardar-resultado-piloto` | `POST /api/pilotos` |

## Configuración que necesita el proceso en Flowable

El `worker-prospeccion` se configura mediante variables de entorno (definidas en `application.properties`):

- `FLOWABLE_URL`: dirección del servidor (por defecto `https://trial.flowable.com/work`).
- `FLOWABLE_TOKEN` (o `FLOWABLE_USUARIO` y `FLOWABLE_CLAVE`): credenciales de acceso. **No subir tokens al repositorio.**
- `SERVICIO_PROSPECCION_URL`: URL del servicio REST (por defecto `http://localhost:8081`).
- `worker-id`: `worker-prospeccion` (intervalo de *polling*: `5s`).

## Web services implementados y previstos

- **Implementado y verificado (Entrega 1):**
  - `GET /api/empresas`: lista empresas registradas en memoria (`200 OK`).
  - `POST /api/empresas`: registra una empresa nueva (`201 Created`, normaliza RUT y asigna ID `EMP-XXXX` con estado `NUEVA`) y rechaza RUT duplicado (`409 Conflict`).
- **Previstos / alineados en tópicos del worker:**
  - `POST /api/oportunidades` (tópico `evaluar-oportunidad`).
  - `POST /api/pilotos` (tópico `guardar-resultado-piloto`).

## Ejecutar

Requiere Java 17 o superior y Maven. Cada componente usa su propia terminal (PowerShell).

1. Servicio, en el puerto `8081`:
```powershell
cd Proyecto-1\servicio-prospeccion
mvn spring-boot:run
```

2. Worker (requiere token de acceso de Flowable):
```powershell
cd Proyecto-1\worker-prospeccion
$env:FLOWABLE_TOKEN="tu-token"
mvn spring-boot:run
```

Probar el servicio sin Flowable:
```powershell
$empresa = '{"nombre":"Bodega de prueba","rut":"12.345.678-5","rubro":"Bodegaje","ciudad":"Talca"}'
Invoke-WebRequest http://localhost:8081/api/empresas -Method Post -ContentType "application/json" -Body $empresa -UseBasicParsing
```
Responde `201`. Si se repite, responde `409`, porque la empresa ya existe.

## Pruebas automáticas y evidencias (Entrega 1)

Pruebas automáticas: `mvn test` en cada carpeta.

- `servicio-prospeccion` (`ServicioProspeccionTest`): 6 pruebas ejecutadas, 0 fallos, 0 errores, 0 omitidas (`BUILD SUCCESS`).
  ![Pruebas servicio-prospeccion](evidencias/01-pruebas-servicio.png)
- `worker-prospeccion` (`ClienteProspeccionTest`): 3 pruebas ejecutadas, 0 fallos, 0 errores, 0 omitidas (`BUILD SUCCESS`).
  ![Pruebas worker-prospeccion](evidencias/02-pruebas-worker.png)
- Registro inicial (`POST /api/empresas` -> `201 Created`, `EMP-0001`).
  ![Registro 201](evidencias/03-registro-201.png)
- Consulta de empresas (`GET http://localhost:8081/api/empresas` -> `200 OK`).
  ![Lista de empresas](evidencias/04-lista-empresas.png)
- Control de duplicado (`POST /api/empresas` repetido -> `409 Conflict`).
  ![Duplicado 409](evidencias/05-duplicado-409.png)

## Limitaciones de la Entrega 1

- Los datos se guardan en memoria: se pierden al reiniciar el servicio. La base SQL está planificada.
- No reinicies el servicio con un proceso a medio camino, porque la empresa registrada dejaría de existir.
- Una oportunidad es viable si el promedio de impacto, urgencia y factibilidad es 3 o más. Es un supuesto del equipo, pendiente de validar con el emprendedor.
- La integración extremo a extremo con una instancia activa de Flowable (credenciales/*polling* en vivo y enlace final en `BPMN/TO-BE.bpmn`) queda pendiente para la siguiente entrega.
