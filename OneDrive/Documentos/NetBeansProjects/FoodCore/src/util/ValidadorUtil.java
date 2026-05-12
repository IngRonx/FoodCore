package com.foodcore.util;

public class ValidadorUtil {

    private ValidadorUtil() {}

    public static boolean esVacio(String texto) {
        return texto == null || texto.trim().isEmpty();
    }

    public static boolean esCorreoValido(String correo) {
        return correo != null && correo.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$");
    }

    public static boolean esPrecioValido(double precio) {
        return precio > 0;
    }

    public static boolean esCantidadValida(int cantidad) {
        return cantidad > 0;
    }

    public static boolean esCantidadValida(double cantidad) {
        return cantidad > 0;
    }
}
