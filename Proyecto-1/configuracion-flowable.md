# Configuración que necesita el TO-BE en Flowable

Los nombres deben coincidir exactamente, con las mismas mayúsculas y minúsculas.

## 1. Tareas de sistema

Hoy son tareas de servicio sin implementación. Deben ser de tipo **External worker**, con estos tópicos:

| Tarea | Tópico | Variables que devuelve |
|---|---|---|
| Registrar Prospecto en BD | `registrar-prospecto` | `empresaRegistrada` (sí/no), `mensajeRegistro`, `empresaId` |
| Evaluar y registrar oportunidad en sistema | `evaluar-oportunidad` | `oportunidadViable` (sí/no), `puntajeOportunidad`, `oportunidadId` |
| Guardar resultado de Piloto en BD | `guardar-resultado-piloto` | `pilotoValidado` (sí/no), `pilotoId` |

## 2. Formularios

| Tarea | Campo | Tipo | Obligatorio |
|---|---|---|---|
| Registrar Empresa prospecto | `nombreEmpresa` | texto | Sí |
| | `rutEmpresa`, `rubroEmpresa`, `ciudadEmpresa`, `nombreContacto`, `medioContacto` | texto | No |
| Registrar Entrevista y necesidad detectada | `necesidadDetectada` | texto largo | Sí |
| | `areaLogistica` | lista: inventario, almacenamiento, transporte, distribución, pedidos, proveedores | Sí |
| | `impacto`, `urgencia`, `factibilidad` | número entero de 1 a 5 | Sí |
| Registro Resultado de Prueba Piloto | `resultadoPiloto` | texto largo | Sí |
| | `respondeNecesidad` | casilla sí/no | Sí, con valor inicial "no" |

## 3. Compuertas

Las flechas SI y NO todavía no tienen condición.

| Compuerta | Flecha SI | Flecha NO |
|---|---|---|
| ¿Existe oportunidad viable? | `${oportunidadViable}` | `${!oportunidadViable}` |
| ¿Se valida la propuesta? | `${pilotoValidado}` | `${!pilotoValidado}` |

## 4. Compuerta que conviene agregar

Después de "Registrar Prospecto en BD", una compuerta **¿Empresa registrada?**

- SI, `${empresaRegistrada}`: sigue a "Registrar Entrevista y necesidad detectada".
- NO, `${!empresaRegistrada}`: vuelve a "Registrar Empresa prospecto", mostrando `mensajeRegistro`.

Sin ella, una empresa repetida o con RUT inválido avanza igual y el proceso falla en la tarea siguiente.

## 5. Identificadores con espacios

`REGISTRO EMPRESA`, `Propuesta modificada` y las flechas `SECUENCIA 1` a `SECUENCIA 9` tienen espacios en su
id. BPMN no los admite y pueden dar error al desplegar, sobre todo al migrar a Flowable OSS. Conviene usar
guion bajo: `REGISTRO_EMPRESA`.

## Datos para la base SQL

| Tabla | Columnas |
|---|---|
| `empresa` | `id`, `nombre`, `rut` (único, opcional), `rubro`, `ciudad`, `nombre_contacto`, `medio_contacto`, `estado`, `referencia_proceso`, `registrada_en` |
| `oportunidad` | `id`, `empresa_id`, `necesidad`, `area_logistica`, `puntaje`, `viable`, `referencia_proceso` |
| `piloto` | `id`, `oportunidad_id`, `resultado`, `validado`, `referencia_proceso` |
