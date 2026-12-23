package cl.prospeccion.servicio;

public record SolicitudOportunidad(
        String empresaId,
        String necesidad,
        String areaLogistica,
        Integer impacto,
        Integer urgencia,
        Integer factibilidad,
        String referenciaProceso) {
}
