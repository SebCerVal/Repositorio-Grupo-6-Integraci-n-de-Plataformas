package cl.prospeccion.worker;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.Map;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class ClienteProspeccion {

    private final HttpClient http = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(5)).build();
    private final ObjectMapper json = new ObjectMapper();
    private final String url;

    public ClienteProspeccion(@Value("${servicio.prospeccion.url}") String url) {
        this.url = url;
    }

    public record Respuesta(boolean aceptada, JsonNode datos, String mensaje) {
    }

    public Respuesta enviar(String ruta, Map<String, Object> datos) throws IOException, InterruptedException {
        HttpRequest solicitud = HttpRequest.newBuilder(URI.create(url + ruta))
                .timeout(Duration.ofSeconds(15))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofByteArray(json.writeValueAsBytes(datos)))
                .build();
        HttpResponse<byte[]> respuesta = http.send(solicitud, HttpResponse.BodyHandlers.ofByteArray());
        int codigo = respuesta.statusCode();
        if (codigo != 200 && codigo != 201 && codigo != 400 && codigo != 409) {
            throw new IOException("servicio-prospeccion respondió con el código " + codigo);
        }
        JsonNode cuerpo = json.readTree(respuesta.body());
        boolean aceptada = codigo < 400;
        return new Respuesta(aceptada, cuerpo, aceptada ? "Registro correcto"
                : cuerpo.path("mensaje").asText("Datos no válidos"));
    }
}
