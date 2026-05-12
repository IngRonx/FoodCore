package com.foodcore.util;

public class PasswordUtil {

    private PasswordUtil() {}

    public static String hashPassword(String password) {
        // TODO: implementar hash seguro (ej: SHA-256 o BCrypt)
        return password;
    }

    public static boolean verificar(String passwordIngresada, String hashAlmacenado) {
        // TODO: comparar hash
        return hashPassword(passwordIngresada).equals(hashAlmacenado);
    }
}
