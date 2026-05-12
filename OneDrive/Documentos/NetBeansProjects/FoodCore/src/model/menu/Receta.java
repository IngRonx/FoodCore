package com.foodcore.model.menu;

import com.foodcore.model.inventario.Ingrediente;
import java.util.ArrayList;
import java.util.List;

public class Receta {

    private int id;
    private Producto producto;
    private List<DetalleReceta> detalles;

    public Receta() {
        this.detalles = new ArrayList<>();
    }

    public Receta(int id, Producto producto) {
        this.id = id;
        this.producto = producto;
        this.detalles = new ArrayList<>();
    }

    public void agregarIngrediente(Ingrediente ingrediente, double cantidad, String unidad) {
        detalles.add(new DetalleReceta(0, this, ingrediente, cantidad, unidad));
    }

    public boolean sePuedePrepararCon(List<Ingrediente> inventario) {
        // TODO: verificar si hay stock suficiente para cada ingrediente de la receta
        return false;
    }

    public double calcularCosto() {
        // TODO: calcular costo total de ingredientes
        return 0;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Producto getProducto() { return producto; }
    public void setProducto(Producto producto) { this.producto = producto; }

    public List<DetalleReceta> getDetalles() { return detalles; }
    public void setDetalles(List<DetalleReceta> detalles) { this.detalles = detalles; }
}
