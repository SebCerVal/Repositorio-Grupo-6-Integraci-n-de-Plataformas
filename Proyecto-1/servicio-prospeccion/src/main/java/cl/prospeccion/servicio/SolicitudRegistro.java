package cl.prospeccion.servicio;

public record SolicitudRegistro(
        String nombre,
        String rut,
        String rubro,
        String ciudad,
        String nombreContacto,
        String medioContacto,
        String referenciaProceso) {
}
