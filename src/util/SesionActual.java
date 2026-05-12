package com.foodcore.util;

import com.foodcore.model.usuario.Usuario;

public class SesionActual {

    private static SesionActual instancia;
    private Usuario usuarioLogueado;

    private SesionActual() {}

    public static SesionActual getInstancia() {
        if (instancia == null) {
            instancia = new SesionActual();
        }
        return instancia;
    }

    public void iniciarSesion(Usuario usuario) {
        this.usuarioLogueado = usuario;
    }

    public void cerrarSesion() {
        this.usuarioLogueado = null;
    }

    public Usuario getUsuario() {
        return usuarioLogueado;
    }

    public boolean haySesionActiva() {
        return usuarioLogueado != null;
    }
}
