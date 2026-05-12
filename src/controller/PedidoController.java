package com.foodcore.controller;

import com.foodcore.dao.PedidoDao;
import com.foodcore.model.menu.Producto;
import com.foodcore.model.pedido.EstadoPedido;
import com.foodcore.model.pedido.Pedido;
import com.foodcore.model.sede.Mesa;
import com.foodcore.model.usuario.Usuario;
import java.util.List;

public class PedidoController {

    private final PedidoDao pedidoDao;
    private final InventarioController inventarioController;

    public PedidoController() {
        this.pedidoDao = new PedidoDao();
        this.inventarioController = new InventarioController();
    }

    public Pedido crearPedido(Mesa mesa, Usuario usuario) {
        Pedido pedido = new Pedido(0, mesa, usuario, "");
        mesa.ocupar();
        pedidoDao.guardar(pedido);
        return pedido;
    }

    public void agregarProducto(Pedido pedido, Producto producto, int cantidad, String observacion) {
        pedido.agregarProducto(producto, cantidad, observacion);
        pedidoDao.actualizar(pedido);
    }

    public void confirmarPedido(Pedido pedido) {
        pedido.confirmar();
        inventarioController.descontarIngredientes(pedido);
        pedidoDao.actualizar(pedido);
    }

    public void cancelarPedido(Pedido pedido) {
        pedido.cancelar();
        pedidoDao.actualizar(pedido);
    }

    public void cambiarEstado(Pedido pedido, EstadoPedido estado) {
        pedido.cambiarEstado(estado);
        pedidoDao.actualizar(pedido);
    }

    public double calcularTotal(Pedido pedido) {
        return pedido.calcularTotal();
    }

    public List<Pedido> listarPorSede(int sedeId) {
        return pedidoDao.listarPorSede(sedeId);
    }
}
