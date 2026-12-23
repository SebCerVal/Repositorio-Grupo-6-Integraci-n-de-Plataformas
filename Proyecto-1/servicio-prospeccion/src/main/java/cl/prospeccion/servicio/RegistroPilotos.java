package cl.prospeccion.servicio;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class RegistroPilotos {

    private final RegistroOportunidades oportunidades;
    private final List<Piloto> pilotos = new ArrayList<>();

    public RegistroPilotos(RegistroOportunidades oportunidades) {
        this.oportunidades = oportunidades;
    }

    public synchronized Piloto registrar(SolicitudPiloto s) {
        for (Piloto p : pilotos) {
            if (s.referenciaProceso() != null && s.referenciaProceso().equals(p.referenciaProceso())) {
                return p;
            }
        }
        if (s.oportunidadId() == null || !oportunidades.existe(s.oportunidadId())) {
            throw new DatosInvalidosException("La oportunidad " + s.oportunidadId() + " no está registrada");
        }
        if (s.resultado() == null || s.resultado().isBlank()) {
            throw new DatosInvalidosException("El resultado del piloto es obligatorio");
        }
        if (s.respondeNecesidad() == null) {
            throw new DatosInvalidosException("Falta indicar si el piloto respondió a la necesidad");
        }
        Piloto piloto = new Piloto(
                String.format("PIL-%04d", pilotos.size() + 1),
                s.oportunidadId(),
                s.resultado().strip(),
                s.respondeNecesidad(),
                s.referenciaProceso());
        pilotos.add(piloto);
        return piloto;
    }

    public synchronized List<Piloto> listar() {
        return List.copyOf(pilotos);
    }
}
