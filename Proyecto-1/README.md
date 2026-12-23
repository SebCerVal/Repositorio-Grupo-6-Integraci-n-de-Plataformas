# Proyecto-1: web service Java y external worker

```
Flowable (TO-BE) → worker-prospeccion → servicio-prospeccion
        ↑                  │
        └──── resultado ───┘
```

| Carpeta | Responsabilidad |
|---|---|
| `servicio-prospeccion` | Web service REST. Registra empresas, evalúa oportunidades y guarda resultados de pilotos. No conoce Flowable. |
| `worker-prospeccion` | External worker. Pide trabajo a Flowable, llama al servicio y devuelve el resultado al proceso. |

## Relación con `BPMN/TO-BE.bpmn`

| Tarea del proceso | Tópico | Web service |
|---|---|---|
| Registrar Prospecto en BD | `registrar-prospecto` | `POST /api/empresas` |
| Evaluar y registrar oportunidad en sistema | `evaluar-oportunidad` | `POST /api/oportunidades` |
| Guardar resultado de Piloto en BD | `guardar-resultado-piloto` | `POST /api/pilotos` |

- [Configuración que necesita el proceso en Flowable](configuracion-flowable.md)
- [Web services implementados y previstos](servicios-previstos.md)

## Ejecutar

Requiere Java 17 o superior y Maven. Cada componente usa su propia terminal (PowerShell).

**1. Servicio**, en el puerto 8081:

```powershell
cd Proyecto-1\servicio-prospeccion
mvn spring-boot:run
```

**2. Worker.** Necesita un token de acceso de Flowable. No lo subas al repositorio.

```powershell
cd Proyecto-1\worker-prospeccion
$env:FLOWABLE_TOKEN="tu-token"
mvn spring-boot:run
```

Por defecto se conecta a `https://trial.flowable.com/work`; para otra dirección, define `FLOWABLE_URL`.

**Probar el servicio sin Flowable:**

```powershell
$empresa = '{"nombre":"Bodega de prueba","rut":"12.345.678-5","rubro":"Bodegaje","ciudad":"Talca"}'
Invoke-WebRequest http://localhost:8081/api/empresas -Method Post -ContentType "application/json" -Body $empresa -UseBasicParsing
```

Responde `201`. Si se repite, responde `409`, porque la empresa ya existe.

**Pruebas automáticas:** `mvn test` en cada carpeta.

## Limitaciones de la Entrega 1

- Los datos se guardan en memoria: se pierden al reiniciar el servicio. La base SQL está planificada.
- No reinicies el servicio con un proceso a medio camino, porque la empresa registrada dejaría de existir.
- Una oportunidad es viable si el promedio de impacto, urgencia y factibilidad es 3 o más. Es un **supuesto**
  del equipo, pendiente de validar con el emprendedor.
