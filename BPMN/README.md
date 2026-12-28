## Diagnóstico y Supuestos — Modelo BPMN AS-IS

- **Hechos confirmados:** Emprendimiento de Ingeniería en Logística en Talca en etapa inicial, sin producto comercial definido; prospección, contacto, reuniones y evaluación de necesidades ocurren de forma informal y sin registro centralizado (`BPMN/AS-IS.bpmn`).
- **Preguntas pendientes (a validar mediante el video para el emprendedor):**
  1. Qué canales y frecuencia usa hoy para contactar y hacer seguimiento a empresas prospecto.
  2. Qué criterios reales determinan si una necesidad logística es viable o se descarta.
  3. Cómo se acuerdan y documentan hoy las pruebas piloto con pymes.
- **Supuestos actuales:**
  - El recorrido secuencial (búsqueda → contacto → reunión → evaluación informal → compuerta de viabilidad) representa el flujo base observado.
  - Se asume una regla provisional de viabilidad (promedio de impacto, urgencia y factibilidad mayor o igual a 3) hasta confirmarla con la respuesta del emprendedor tras el envío del video. 

  **## Diagnóstico y Supuestos — Modelo BPMN TO-BE

- **Mejoras vinculadas al problema:**
  - Formaliza el ingreso de prospectos y entrevistas para evitar seguimiento disperso o pérdida de antecedentes.
  - Separa responsabilidades en carriles (`Emprendedor` y `Web Service`) y modela las 3 tareas automáticas (`ServiceTask_28`, `ServiceTask_6`, `ServiceTask_31`).
  - Estructura la toma de decisiones en compuertas (`¿Existe oportunidad viable?` y `¿Se valida la propuesta?`) para decidir si se descarta, modifica o valida una solución.
- **Supuestos y pendientes técnicos (Entrega 1):**
  - Se asume que el prototipo en Flowable Enterprise y la persistencia en memoria de `Proyecto-1/` son transitorios (la base SQL está planificada para entregas siguientes).
  - Falta verificar en el XML de `TO-BE.bpmn` que los `serviceTask` tengan asignados los tópicos del external worker (`registrar-prospecto`, `evaluar-oportunidad`, `guardar-resultado-piloto`), condiciones explícitas en las compuertas y cierre limpio en `</definitions>`.
  - La validación de criterios reales de viabilidad y piloto queda sujeta a la respuesta del emprendedor tras el envío del video.**
