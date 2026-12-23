package cl.prospeccion.servicio;

public record SolicitudPiloto(
        String oportunidadId,
        String resultado,
        Boolean respondeNecesidad,
        String referenciaProceso) {
}
