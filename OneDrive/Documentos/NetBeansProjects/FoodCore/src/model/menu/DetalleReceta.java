package com.foodcore.model.menu;

import com.foodcore.model.inventario.Ingrediente;

public class DetalleReceta {

    private int id;
    private Receta receta;
    private Ingrediente ingrediente;
    private double cantidad;
    private String unidad;

    public DetalleReceta() {}

    public DetalleReceta(int id, Receta receta, Ingrediente ingrediente,
                         double cantidad, String unidad) {
        this.id = id;
        this.receta = receta;
        this.ingrediente = ingrediente;
        this.cantidad = cantidad;
        this.unidad = unidad;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Receta getReceta() { return receta; }
    public void setReceta(Receta receta) { this.receta = receta; }

    public Ingrediente getIngrediente() { return ingrediente; }
    public void setIngrediente(Ingrediente ingrediente) { this.ingrediente = ingrediente; }

    public double getCantidad() { return cantidad; }
    public void setCantidad(double cantidad) { this.cantidad = cantidad; }

    public String getUnidad() { return unidad; }
    public void setUnidad(String unidad) { this.unidad = unidad; }
}
