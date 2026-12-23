package cl.prospeccion.servicio;

final class Rut {

    private Rut() {
    }

    static String normalizar(String valor) {
        String limpio = valor.replaceAll("[.\\-\\s]", "").toUpperCase();
        if (!limpio.matches("[0-9]{6,8}[0-9K]")) {
            throw new DatosInvalidosException("El RUT no tiene un formato válido");
        }
        String cuerpo = limpio.substring(0, limpio.length() - 1);
        char digito = limpio.charAt(limpio.length() - 1);
        if (digito != digitoVerificador(cuerpo)) {
            throw new DatosInvalidosException("El dígito verificador del RUT no es correcto");
        }
        return Integer.parseInt(cuerpo) + "-" + digito;
    }

    private static char digitoVerificador(String cuerpo) {
        int suma = 0;
        int factor = 2;
        for (int i = cuerpo.length() - 1; i >= 0; i--) {
            suma += (cuerpo.charAt(i) - '0') * factor;
            factor = factor == 7 ? 2 : factor + 1;
        }
        int resto = 11 - suma % 11;
        return switch (resto) {
            case 11 -> '0';
            case 10 -> 'K';
            default -> (char) ('0' + resto);
        };
    }
}
