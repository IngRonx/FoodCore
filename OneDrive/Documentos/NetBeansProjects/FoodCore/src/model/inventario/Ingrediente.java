package com.foodcore.model.inventario;

import com.foodcore.model.sede.Sede;

public class Ingrediente {

    private int id;
    private String nombre;
    private double cantidadDisponible;
    private String unidadMedida;
    private double stockMinimo;
    private Sede sede;

    public Ingrediente() {}

    public Ingrediente(int id, String nombre, double cantidadDisponible,
                       String unidadMedida, double stockMinimo, Sede sede) {
        this.id = id;
        this.nombre = nombre;
        this.cantidadDisponible = cantidadDisponible;
        this.unidadMedida = unidadMedida;
        this.stockMinimo = stockMinimo;
        this.sede = sede;
    }

    public void descontar(double cantidad) {
        // TODO: validar que no quede negativo
        this.cantidadDisponible -= cantidad;
    }

    public void reponer(double cantidad) {
        this.cantidadDisponible += cantidad;
    }

    public boolean estaEnStockMinimo() {
        return cantidadDisponible <= stockMinimo;
    }

    public boolean hayStockParaCantidad(double cantidadRequerida) {
        return cantidadDisponible >= cantidadRequerida;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public double getCantidadDisponible() { return cantidadDisponible; }
    public void setCantidadDisponible(double cantidadDisponible) { this.cantidadDisponible = cantidadDisponible; }

    public String getUnidadMedida() { return unidadMedida; }
    public void setUnidadMedida(String unidadMedida) { this.unidadMedida = unidadMedida; }

    public double getStockMinimo() { return stockMinimo; }
    public void setStockMinimo(double stockMinimo) { this.stockMinimo = stockMinimo; }

    public Sede getSede() { return sede; }
    public void setSede(Sede sede) { this.sede = sede; }

    @Override
    public String toString() { return nombre + " (" + cantidadDisponible + " " + unidadMedida + ")"; }
}
