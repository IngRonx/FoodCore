package com.foodcore.model.usuario;

import com.foodcore.model.sede.Sede;

public class Administrador extends Usuario {

    private Sede sede;

    public Administrador() {
    }

    public Administrador(int id, String nombre, String apellido,
                         String correo, String contrasena,
                         String telefono, boolean activo, Sede sede) {

        super(id, nombre, apellido, correo, contrasena, telefono, activo);
        this.sede = sede;
    }

    public Rol getRol() {
        return Rol.ADMINISTRADOR;
    }

    public Sede getSede() {
        return sede;
    }

    public void setSede(Sede sede) {
        this.sede = sede;
    }
}
