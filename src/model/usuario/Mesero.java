package com.foodcore.model.usuario;

import com.foodcore.model.sede.Sede;

public class Mesero extends Usuario {

    private Sede sede;

    public Mesero() {}

    public Mesero(int id, String nombre, String apellido, String correo,
                  String contrasena, String telefono, boolean activo, Sede sede) {
        super(id, nombre, apellido, correo, contrasena, telefono, activo);
        this.sede = sede;
    }

    @Override
    public Rol getRol() {
        return Rol.MESERO;
    }

    public Sede getSede() { return sede; }
    public void setSede(Sede sede) { this.sede = sede; }
}
