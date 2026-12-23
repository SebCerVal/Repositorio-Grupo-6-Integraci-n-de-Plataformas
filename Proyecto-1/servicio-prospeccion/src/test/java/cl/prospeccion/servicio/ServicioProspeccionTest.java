package cl.prospeccion.servicio;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

class ServicioProspeccionTest {

    private final RegistroEmpresas empresas = new RegistroEmpresas();
    private final RegistroOportunidades oportunidades = new RegistroOportunidades(empresas);
    private final MockMvc api = MockMvcBuilders
            .standaloneSetup(new EmpresaController(empresas), new OportunidadController(oportunidades),
                    new PilotoController(new RegistroPilotos(oportunidades)))
            .setControllerAdvice(new ManejoErrores())
            .build();

    private ResultActions enviar(String ruta, String json) throws Exception {
        return api.perform(post(ruta).contentType(MediaType.APPLICATION_JSON).content(json));
    }

    private ResultActions registrar(String json) throws Exception {
        return enviar("/api/empresas", json);
    }

    @Test
    void registraYConsulta() throws Exception {
        registrar("{\"nombre\":\" Bodega Uno \",\"rut\":\"12.345.678-5\"}")
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value("EMP-0001"))
                .andExpect(jsonPath("$.nombre").value("Bodega Uno"))
                .andExpect(jsonPath("$.rut").value("12345678-5"))
                .andExpect(jsonPath("$.ciudad").value("Talca"))
                .andExpect(jsonPath("$.estado").value("NUEVA"));
        api.perform(get("/api/empresas/EMP-0001")).andExpect(status().isOk());
        api.perform(get("/api/empresas/EMP-9999")).andExpect(status().isNotFound());
        api.perform(get("/api/empresas")).andExpect(jsonPath("$.length()").value(1));
    }

    @Test
    void rechazaDatosInvalidos() throws Exception {
        registrar("{\"nombre\":\"  \"}").andExpect(status().isBadRequest());
        registrar("{\"nombre\":\"X\",\"rut\":\"12.345.678-9\"}")
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.mensaje").exists());
    }

    @Test
    void rechazaDuplicadas() throws Exception {
        registrar("{\"nombre\":\"Bodega\",\"rut\":\"12345678-5\"}").andExpect(status().isCreated());
        registrar("{\"nombre\":\"Otro nombre\",\"rut\":\"12.345.678-5\"}").andExpect(status().isConflict());
        registrar("{\"nombre\":\"BODEGA\"}").andExpect(status().isConflict());
        registrar("{\"nombre\":\"Bodega\",\"rut\":\"10.000.013-K\"}").andExpect(status().isCreated());
    }

    @Test
    void unReintentoDelMismoProcesoNoDuplica() throws Exception {
        String json = "{\"nombre\":\"Bodega\",\"referenciaProceso\":\"P-1\"}";
        registrar(json).andExpect(status().isCreated());
        registrar(json).andExpect(status().isOk()).andExpect(jsonPath("$.id").value("EMP-0001"));
    }

    @Test
    void evaluaLaOportunidadSegunElPuntaje() throws Exception {
        registrar("{\"nombre\":\"Bodega\"}");
        String base = "{\"empresaId\":\"EMP-0001\",\"necesidad\":\"Quiebres de stock\",";
        enviar("/api/oportunidades", base + "\"impacto\":5,\"urgencia\":4,\"factibilidad\":4}")
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.puntaje").value(4.3))
                .andExpect(jsonPath("$.viable").value(true));
        enviar("/api/oportunidades", base + "\"impacto\":2,\"urgencia\":3,\"factibilidad\":3}")
                .andExpect(jsonPath("$.viable").value(false));
        enviar("/api/oportunidades", base + "\"impacto\":6,\"urgencia\":3,\"factibilidad\":3}")
                .andExpect(status().isBadRequest());
        enviar("/api/oportunidades", "{\"empresaId\":\"EMP-9999\",\"necesidad\":\"X\"}")
                .andExpect(status().isBadRequest());
    }

    @Test
    void registraElResultadoDelPiloto() throws Exception {
        registrar("{\"nombre\":\"Bodega\"}");
        enviar("/api/oportunidades", "{\"empresaId\":\"EMP-0001\",\"necesidad\":\"Stock\","
                + "\"impacto\":5,\"urgencia\":4,\"factibilidad\":4}");
        enviar("/api/pilotos", "{\"oportunidadId\":\"OPO-0001\",\"resultado\":\"Menos quiebres\","
                + "\"respondeNecesidad\":true}")
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value("PIL-0001"))
                .andExpect(jsonPath("$.validado").value(true));
        enviar("/api/pilotos", "{\"oportunidadId\":\"OPO-0001\",\"resultado\":\"X\"}")
                .andExpect(status().isBadRequest());
    }
}
