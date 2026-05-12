package com.foodcore.dao;

import com.foodcore.model.usuario.Usuario;
import com.foodcore.util.ConexionDB;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDao implements IGenericDao<Usuario> {

    private final Connection conexion;

    public UsuarioDao() {
        this.conexion = ConexionDB.getInstancia().getConexion();
    }

    @Override
    public void guardar(Usuario usuario) {
        String sql = "INSERT INTO usuario (nombre, apellido, correo, contrasena, rol, telefono, activo, sede_id) VALUES (?,?,?,?,?,?,?,?)";
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setString(1, usuario.getNombre());
            stmt.setString(2, usuario.getApellido());
            stmt.setString(3, usuario.getCorreo());
            stmt.setString(4, usuario.getContrasena());
            stmt.setString(5, usuario.getRol().name());
            stmt.setString(6, usuario.getTelefono());
            stmt.setBoolean(7, usuario.isActivo());
            stmt.setNull(8, Types.INTEGER); // TODO: asignar sede_id según rol
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error al guardar usuario: " + e.getMessage());
        }
    }

    @Override
    public void actualizar(Usuario usuario) {
        String sql = "UPDATE usuario SET nombre=?, apellido=?, correo=?, telefono=?, activo=? WHERE id=?";
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setString(1, usuario.getNombre());
            stmt.setString(2, usuario.getApellido());
            stmt.setString(3, usuario.getCorreo());
            stmt.setString(4, usuario.getTelefono());
            stmt.setBoolean(5, usuario.isActivo());
            stmt.setInt(6, usuario.getId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error al actualizar usuario: " + e.getMessage());
        }
    }

    @Override
    public void eliminar(int id) {
        String sql = "UPDATE usuario SET activo = 0 WHERE id = ?";
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error al eliminar usuario: " + e.getMessage());
        }
    }

    @Override
    public Usuario buscarPorId(int id) {
        // TODO: implementar consulta y mapeo
        return null;
    }

    @Override
    public List<Usuario> listarTodos() {
        // TODO: implementar consulta y mapeo
        return new ArrayList<>();
    }

    public Usuario buscarPorCorreo(String correo) {
        // TODO: implementar para el login
        return null;
    }

    public List<Usuario> listarPorSede(int sedeId) {
        // TODO: implementar filtrado por sede
        return new ArrayList<>();
    }
}
