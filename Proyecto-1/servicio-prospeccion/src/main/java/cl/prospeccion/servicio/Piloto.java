package cl.prospeccion.servicio;

public record Piloto(
        String id,
        String oportunidadId,
        String resultado,
        boolean validado,
        String referenciaProceso) {
}
