package com.foodcore.model.inventario;

import com.foodcore.model.usuario.Usuario;
import java.util.Date;

public class MovimientoInventario {

    private int id;
    private Ingrediente ingrediente;
    private TipoMovimiento tipo;
    private double cantidad;
    private Date fecha;
    private Usuario usuario;
    private String descripcion;

    public MovimientoInventario() {
        this.fecha = new Date();
    }

    public MovimientoInventario(int id, Ingrediente ingrediente, TipoMovimiento tipo,
                                double cantidad, Usuario usuario, String descripcion) {
        this.id = id;
        this.ingrediente = ingrediente;
        this.tipo = tipo;
        this.cantidad = cantidad;
        this.fecha = new Date();
        this.usuario = usuario;
        this.descripcion = descripcion;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Ingrediente getIngrediente() { return ingrediente; }
    public void setIngrediente(Ingrediente ingrediente) { this.ingrediente = ingrediente; }

    public TipoMovimiento getTipo() { return tipo; }
    public void setTipo(TipoMovimiento tipo) { this.tipo = tipo; }

    public double getCantidad() { return cantidad; }
    public void setCantidad(double cantidad) { this.cantidad = cantidad; }

    public Date getFecha() { return fecha; }
    public void setFecha(Date fecha) { this.fecha = fecha; }

    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
}
