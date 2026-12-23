package cl.prospeccion.servicio;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class RegistroOportunidades {

    static final double PUNTAJE_MINIMO = 3.0;

    private final RegistroEmpresas empresas;
    private final List<Oportunidad> oportunidades = new ArrayList<>();

    public RegistroOportunidades(RegistroEmpresas empresas) {
        this.empresas = empresas;
    }

    public synchronized Oportunidad registrar(SolicitudOportunidad s) {
        for (Oportunidad o : oportunidades) {
            if (s.referenciaProceso() != null && s.referenciaProceso().equals(o.referenciaProceso())) {
                return o;
            }
        }
        if (s.empresaId() == null || empresas.buscar(s.empresaId()).isEmpty()) {
            throw new DatosInvalidosException("La empresa " + s.empresaId() + " no está registrada");
        }
        if (s.necesidad() == null || s.necesidad().isBlank()) {
            throw new DatosInvalidosException("La necesidad detectada es obligatoria");
        }
        double puntaje = (nota("impacto", s.impacto()) + nota("urgencia", s.urgencia())
                + nota("factibilidad", s.factibilidad())) / 3.0;
        Oportunidad oportunidad = new Oportunidad(
                String.format("OPO-%04d", oportunidades.size() + 1),
                s.empresaId(),
                s.necesidad().strip(),
                s.areaLogistica(),
                Math.round(puntaje * 10) / 10.0,
                puntaje >= PUNTAJE_MINIMO,
                s.referenciaProceso());
        oportunidades.add(oportunidad);
        return oportunidad;
    }

    public synchronized boolean existe(String id) {
        return oportunidades.stream().anyMatch(o -> o.id().equals(id));
    }

    public synchronized List<Oportunidad> listar() {
        return List.copyOf(oportunidades);
    }

    private static int nota(String campo, Integer valor) {
        if (valor == null || valor < 1 || valor > 5) {
            throw new DatosInvalidosException("El campo " + campo + " debe estar entre 1 y 5");
        }
        return valor;
    }
}
