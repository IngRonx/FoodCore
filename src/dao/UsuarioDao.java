package dao;

import com.foodcore.dao.IGenericDao;
import com.foodcore.model.usuario.Rol;
import com.foodcore.model.usuario.Usuario;
import com.foodcore.util.ConexionDB;
import com.foodcore.model.usuario.Administrador;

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

        String sql = "INSERT INTO usuarios (nombre_completo, correo, contrasena, rol, activo) VALUES (?,?,?,?,?)";

        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {

            stmt.setString(1, usuario.getNombreCompleto());
            stmt.setString(2, usuario.getCorreo());
            stmt.setString(3, usuario.getContrasena());
            stmt.setString(4, usuario.getRol().name());
            stmt.setBoolean(5, usuario.isActivo());

            stmt.executeUpdate();

        } catch (SQLException e) {

            System.err.println("Error al guardar usuario: " + e.getMessage());

        }
    }

    @Override
    public void actualizar(Usuario usuario) {

        String sql = "UPDATE usuarios SET nombre_completo=?, correo=?, activo=? WHERE id=?";

        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {

            stmt.setString(1, usuario.getNombreCompleto());
            stmt.setString(2, usuario.getCorreo());
            stmt.setBoolean(3, usuario.isActivo());
            stmt.setInt(4, usuario.getId());

            stmt.executeUpdate();

        } catch (SQLException e) {

            System.err.println("Error al actualizar usuario: " + e.getMessage());

        }
    }

    @Override
    public void eliminar(int id) {

        String sql = "UPDATE usuarios SET activo = 0 WHERE id = ?";

        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();

        } catch (SQLException e) {

            System.err.println("Error al eliminar usuario: " + e.getMessage());

        }
    }

    @Override
    public Usuario buscarPorId(int id) {
        return null;
    }

    @Override
    public List<Usuario> listarTodos() {
        return new ArrayList<>();
    }

    public Usuario buscarPorCorreo(String correo) {

        String sql = "SELECT * FROM usuarios WHERE correo = ?";

        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {

            stmt.setString(1, correo);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {

                Usuario usuario = new Administrador();

                usuario.setId(rs.getInt("id"));
                usuario.setCorreo(rs.getString("correo"));
                usuario.setContrasena(rs.getString("contrasena"));
                usuario.setActivo(rs.getBoolean("activo"));
                usuario.setNombre(rs.getString("nombre_completo"));
                usuario.setApellido("");

                return usuario;
            }

        } catch (SQLException e) {

            System.err.println("Error al buscar usuario: " + e.getMessage());

        }

        return null;
    }

    public List<Usuario> listarPorSede(int sedeId) {
        return new ArrayList<>();
    }
}
