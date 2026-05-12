package com.foodcore.dao;

import com.foodcore.model.pedido.Pedido;
import com.foodcore.util.ConexionDB;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PedidoDao implements IGenericDao<Pedido> {

    private final Connection conexion;

    public PedidoDao() {
        this.conexion = ConexionDB.getInstancia().getConexion();
    }

    @Override
    public void guardar(Pedido pedido) {
        String sql = "INSERT INTO pedido (mesa_id, usuario_id, estado, fecha_hora, observaciones) VALUES (?,?,?,?,?)";
        try (PreparedStatement stmt = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setInt(1, pedido.getMesa().getId());
            stmt.setInt(2, pedido.getUsuario().getId());
            stmt.setString(3, pedido.getEstado().name());
            stmt.setTimestamp(4, new Timestamp(pedido.getFechaHora().getTime()));
            stmt.setString(5, pedido.getObservaciones());
            stmt.executeUpdate();
            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                pedido.setId(rs.getInt(1));
            }
        } catch (SQLException e) {
            System.err.println("Error al guardar pedido: " + e.getMessage());
        }
    }

    @Override
    public void actualizar(Pedido pedido) {
        String sql = "UPDATE pedido SET estado=?, observaciones=? WHERE id=?";
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setString(1, pedido.getEstado().name());
            stmt.setString(2, pedido.getObservaciones());
            stmt.setInt(3, pedido.getId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error al actualizar pedido: " + e.getMessage());
        }
    }

    @Override
    public void eliminar(int id) {
        // TODO: implementar cancelación lógica
    }

    @Override
    public Pedido buscarPorId(int id) {
        // TODO: implementar consulta y mapeo
        return null;
    }

    @Override
    public List<Pedido> listarTodos() {
        // TODO: implementar
        return new ArrayList<>();
    }

    public List<Pedido> listarPorMesa(int mesaId) {
        // TODO: filtrar pedidos por mesa
        return new ArrayList<>();
    }

    public List<Pedido> listarPorSede(int sedeId) {
        // TODO: filtrar pedidos por sede
        return new ArrayList<>();
    }
}
