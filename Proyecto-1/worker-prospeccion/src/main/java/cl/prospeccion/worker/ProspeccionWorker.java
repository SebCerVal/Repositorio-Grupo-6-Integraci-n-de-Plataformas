package cl.prospeccion.worker;

import java.util.HashMap;
import java.util.Map;

import com.fasterxml.jackson.databind.JsonNode;

import org.flowable.external.client.AcquiredExternalWorkerJob;
import org.flowable.external.worker.WorkerResult;
import org.flowable.external.worker.WorkerResultBuilder;
import org.flowable.external.worker.annotation.FlowableWorker;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class ProspeccionWorker {

    private static final Logger log = LoggerFactory.getLogger(ProspeccionWorker.class);

    private final ClienteProspeccion servicio;

    public ProspeccionWorker(ClienteProspeccion servicio) {
        this.servicio = servicio;
    }

    @FlowableWorker(topic = "registrar-prospecto")
    public WorkerResult registrarProspecto(AcquiredExternalWorkerJob trabajo, WorkerResultBuilder resultado)
            throws Exception {
        ClienteProspeccion.Respuesta r = servicio.enviar("/api/empresas", datos(trabajo, Map.of(
                "nombre", "nombreEmpresa",
                "rut", "rutEmpresa",
                "rubro", "rubroEmpresa",
                "ciudad", "ciudadEmpresa",
                "nombreContacto", "nombreContacto",
                "medioContacto", "medioContacto")));
        anotar(trabajo, "registrar-prospecto", r);
        WorkerResult.Success exito = resultado.success()
                .variable("empresaRegistrada", r.aceptada())
                .variable("mensajeRegistro", r.mensaje());
        return r.aceptada() ? exito.variable("empresaId", r.datos().path("id").asText()) : exito;
    }

    @FlowableWorker(topic = "evaluar-oportunidad")
    public WorkerResult evaluarOportunidad(AcquiredExternalWorkerJob trabajo, WorkerResultBuilder resultado)
            throws Exception {
        ClienteProspeccion.Respuesta r = servicio.enviar("/api/oportunidades", datos(trabajo, Map.of(
                "empresaId", "empresaId",
                "necesidad", "necesidadDetectada",
                "areaLogistica", "areaLogistica",
                "impacto", "impacto",
                "urgencia", "urgencia",
                "factibilidad", "factibilidad")));
        anotar(trabajo, "evaluar-oportunidad", r);
        if (!r.aceptada()) {
            return resultado.failure().message(r.mensaje()).retries(0);
        }
        JsonNode oportunidad = r.datos();
        return resultado.success()
                .variable("oportunidadId", oportunidad.path("id").asText())
                .variable("puntajeOportunidad", oportunidad.path("puntaje").asDouble())
                .variable("oportunidadViable", oportunidad.path("viable").asBoolean());
    }

    @FlowableWorker(topic = "guardar-resultado-piloto")
    public WorkerResult guardarResultadoPiloto(AcquiredExternalWorkerJob trabajo, WorkerResultBuilder resultado)
            throws Exception {
        ClienteProspeccion.Respuesta r = servicio.enviar("/api/pilotos", datos(trabajo, Map.of(
                "oportunidadId", "oportunidadId",
                "resultado", "resultadoPiloto",
                "respondeNecesidad", "respondeNecesidad")));
        anotar(trabajo, "guardar-resultado-piloto", r);
        if (!r.aceptada()) {
            return resultado.failure().message(r.mensaje()).retries(0);
        }
        return resultado.success()
                .variable("pilotoId", r.datos().path("id").asText())
                .variable("pilotoValidado", r.datos().path("validado").asBoolean());
    }

    private static Map<String, Object> datos(AcquiredExternalWorkerJob trabajo, Map<String, String> campos) {
        Map<String, Object> datos = new HashMap<>();
        campos.forEach((campo, variable) -> datos.put(campo, trabajo.getVariables().get(variable)));
        datos.put("referenciaProceso", trabajo.getScopeId());
        return datos;
    }

    private static void anotar(AcquiredExternalWorkerJob trabajo, String topico, ClienteProspeccion.Respuesta r) {
        log.info("Proceso {} | {} | aceptada={} | {}", trabajo.getScopeId(), topico, r.aceptada(), r.mensaje());
    }
}
