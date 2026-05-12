package com.foodcore.model.usuario;

public class Jefe extends Usuario {

    public Jefe() {}

    public Jefe(int id, String nombre, String apellido, String correo,
                String contrasena, String telefono, boolean activo) {
        super(id, nombre, apellido, correo, contrasena, telefono, activo);
    }

    @Override
    public Rol getRol() {
        return Rol.JEFE;
    }
}
