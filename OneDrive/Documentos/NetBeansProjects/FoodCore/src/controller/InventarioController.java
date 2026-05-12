package com.foodcore.controller;

import com.foodcore.dao.IngredienteDao;
import com.foodcore.model.inventario.Ingrediente;
import com.foodcore.model.menu.DetalleReceta;
import com.foodcore.model.pedido.DetallePedido;
import com.foodcore.model.pedido.Pedido;
import com.foodcore.model.sede.Sede;
import java.util.List;

public class InventarioController {

    private final IngredienteDao ingredienteDao;

    public InventarioController() {
        this.ingredienteDao = new IngredienteDao();
    }

    public void descontarIngredientes(Pedido pedido) {
        for (DetallePedido detalle : pedido.getDetalles()) {
            if (detalle.getProducto().getReceta() != null) {
                for (DetalleReceta dr : detalle.getProducto().getReceta().getDetalles()) {
                    double cantidadTotal = dr.getCantidad() * detalle.getCantidad();
                    dr.getIngrediente().descontar(cantidadTotal);
                    ingredienteDao.actualizar(dr.getIngrediente());
                }
            }
        }
    }

    public List<Ingrediente> listarIngredientesBajoStock(int sedeId) {
        // TODO: retornar ingredientes en o bajo stock mínimo
        return ingredienteDao.listarBajoStockPorSede(sedeId);
    }

    public List<Ingrediente> listarPorSede(int sedeId) {
        return ingredienteDao.listarPorSede(sedeId);
    }

    public void reponerIngrediente(Ingrediente ingrediente, double cantidad) {
        ingrediente.reponer(cantidad);
        ingredienteDao.actualizar(ingrediente);
    }

    public void guardarIngrediente(Ingrediente ingrediente) {
        ingredienteDao.guardar(ingrediente);
    }
}
