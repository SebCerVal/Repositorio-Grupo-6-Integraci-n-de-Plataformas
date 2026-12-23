package cl.prospeccion.servicio;

public record Oportunidad(
        String id,
        String empresaId,
        String necesidad,
        String areaLogistica,
        double puntaje,
        boolean viable,
        String referenciaProceso) {
}
