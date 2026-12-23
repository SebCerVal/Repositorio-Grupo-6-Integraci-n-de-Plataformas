package cl.prospeccion.servicio;

import java.time.Instant;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.stereotype.Service;

@Service
public class RegistroEmpresas {

    private final Map<String, Empresa> empresas = new LinkedHashMap<>();
    private int ultimoNumero = 0;

    public record Resultado(Empresa empresa, boolean nueva) {
    }

    public synchronized Resultado registrar(SolicitudRegistro solicitud) {
        String referencia = limpiar(solicitud.referenciaProceso());
        if (referencia != null) {
            for (Empresa e : empresas.values()) {
                if (referencia.equals(e.referenciaProceso())) {
                    return new Resultado(e, false);
                }
            }
        }

        String nombre = limpiar(solicitud.nombre());
        if (nombre == null) {
            throw new DatosInvalidosException("El nombre de la empresa es obligatorio");
        }
        String rut = limpiar(solicitud.rut());
        if (rut != null) {
            rut = Rut.normalizar(rut);
        }
        String ciudad = limpiar(solicitud.ciudad());
        if (ciudad == null) {
            ciudad = "Talca";
        }
        for (Empresa e : empresas.values()) {
            boolean mismoRut = rut != null && rut.equals(e.rut());
            boolean rutDistintos = rut != null && e.rut() != null && !mismoRut;
            boolean mismoNombre = nombre.equalsIgnoreCase(e.nombre()) && ciudad.equalsIgnoreCase(e.ciudad());
            if (mismoRut || (mismoNombre && !rutDistintos)) {
                throw new EmpresaDuplicadaException(e);
            }
        }

        ultimoNumero++;
        Empresa empresa = new Empresa(
                String.format("EMP-%04d", ultimoNumero),
                nombre,
                rut,
                limpiar(solicitud.rubro()),
                ciudad,
                limpiar(solicitud.nombreContacto()),
                limpiar(solicitud.medioContacto()),
                "NUEVA",
                referencia,
                Instant.now().toString());
        empresas.put(empresa.id(), empresa);
        return new Resultado(empresa, true);
    }

    public synchronized Optional<Empresa> buscar(String id) {
        return Optional.ofNullable(empresas.get(id));
    }

    public synchronized List<Empresa> listar() {
        return new ArrayList<>(empresas.values());
    }

    private static String limpiar(String texto) {
        return texto == null || texto.isBlank() ? null : texto.strip();
    }
}
