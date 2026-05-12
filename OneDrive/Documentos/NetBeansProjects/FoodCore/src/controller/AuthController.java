package com.foodcore.controller;

import com.foodcore.dao.UsuarioDao;
import com.foodcore.model.usuario.Usuario;
import com.foodcore.util.PasswordUtil;
import com.foodcore.util.SesionActual;

public class AuthController {

    private final UsuarioDao usuarioDao;

    public AuthController() {
        this.usuarioDao = new UsuarioDao();
    }

    public boolean login(String correo, String password) {
        Usuario usuario = usuarioDao.buscarPorCorreo(correo);
        if (usuario == null || !usuario.isActivo()) return false;
        boolean credencialesValidas = PasswordUtil.verificar(password, usuario.getContrasena());
        if (credencialesValidas) {
            SesionActual.getInstancia().iniciarSesion(usuario);
            return true;
        }
        return false;
    }

    public void logout() {
        SesionActual.getInstancia().cerrarSesion();
    }

    public Usuario getUsuarioActual() {
        return SesionActual.getInstancia().getUsuario();
    }
}
