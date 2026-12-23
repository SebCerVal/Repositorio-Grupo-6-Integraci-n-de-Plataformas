package cl.prospeccion.servicio;

public class EmpresaDuplicadaException extends RuntimeException {

    public EmpresaDuplicadaException(Empresa existente) {
        super("La empresa ya está registrada con el id " + existente.id() + " (" + existente.nombre() + ")");
    }
}
