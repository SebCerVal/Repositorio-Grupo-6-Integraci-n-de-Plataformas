package cl.prospeccion.worker;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.Map;

import com.sun.net.httpserver.HttpServer;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

class ClienteProspeccionTest {

    private HttpServer servidor;

    private ClienteProspeccion clienteQueRecibe(int codigo, String cuerpo) throws IOException {
        servidor = HttpServer.create(new InetSocketAddress("localhost", 0), 0);
        servidor.createContext("/api/empresas", intercambio -> {
            byte[] datos = cuerpo.getBytes(StandardCharsets.UTF_8);
            intercambio.getRequestBody().readAllBytes();
            intercambio.sendResponseHeaders(codigo, datos.length);
            intercambio.getResponseBody().write(datos);
            intercambio.close();
        });
        servidor.start();
        return new ClienteProspeccion("http://localhost:" + servidor.getAddress().getPort());
    }

    @AfterEach
    void detener() {
        servidor.stop(0);
    }

    @Test
    void registroCorrecto() throws Exception {
        var r = clienteQueRecibe(201, "{\"id\":\"EMP-0001\",\"estado\":\"NUEVA\"}").enviar("/api/empresas", Map.of("nombre", "X"));
        assertTrue(r.aceptada());
        assertEquals("EMP-0001", r.datos().path("id").asText());
    }

    @Test
    void unRechazoNoEsUnaFalla() throws Exception {
        var r = clienteQueRecibe(409, "{\"mensaje\":\"Ya está registrada\"}").enviar("/api/empresas", Map.of("nombre", "X"));
        assertFalse(r.aceptada());
        assertEquals("Ya está registrada", r.mensaje());
    }

    @Test
    void unErrorDelServicioLanzaExcepcionParaReintentar() throws Exception {
        ClienteProspeccion cliente = clienteQueRecibe(500, "{}");
        assertThrows(IOException.class, () -> cliente.enviar("/api/empresas", Map.of("nombre", "X")));
    }
}
