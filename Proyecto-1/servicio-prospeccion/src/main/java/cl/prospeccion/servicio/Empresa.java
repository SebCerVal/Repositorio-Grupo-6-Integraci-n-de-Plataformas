package cl.prospeccion.servicio;

public record Empresa(
        String id,
        String nombre,
        String rut,
        String rubro,
        String ciudad,
        String nombreContacto,
        String medioContacto,
        String estado,
        String referenciaProceso,
        String registradaEn) {
}
