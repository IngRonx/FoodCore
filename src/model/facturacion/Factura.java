package com.foodcore.model.facturacion;

import com.foodcore.model.pedido.Pedido;
import com.foodcore.model.sede.Mesa;
import com.foodcore.model.sede.Sede;
import com.foodcore.model.usuario.Administrador;
import java.util.Date;

public class Factura {

    private int id;
    private Pedido pedido;
    private Mesa mesa;
    private Sede sede;
    private Administrador administrador;
    private double subtotal;
    private double impuesto;
    private double total;
    private MetodoPago metodoPago;
    private Date fechaHora;

    private static final double PORCENTAJE_IMPUESTO = 0.19;

    public Factura() {
        this.fechaHora = new Date();
    }

    public Factura(int id, Pedido pedido, Mesa mesa, Sede sede,
                   Administrador administrador, MetodoPago metodoPago) {
        this.id = id;
        this.pedido = pedido;
        this.mesa = mesa;
        this.sede = sede;
        this.administrador = administrador;
        this.metodoPago = metodoPago;
        this.fechaHora = new Date();
        this.subtotal = pedido.calcularTotal();
        this.impuesto = calcularImpuesto();
        this.total = calcularTotal();
    }

    public double calcularImpuesto() {
        return subtotal * PORCENTAJE_IMPUESTO;
    }

    public double calcularTotal() {
        return subtotal + impuesto;
    }

    public String getResumen() {
        return "Factura #" + id + " | Mesa " + mesa.getNumero()
               + " | Total: $" + total + " | " + metodoPago;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Pedido getPedido() { return pedido; }
    public void setPedido(Pedido pedido) { this.pedido = pedido; }

    public Mesa getMesa() { return mesa; }
    public void setMesa(Mesa mesa) { this.mesa = mesa; }

    public Sede getSede() { return sede; }
    public void setSede(Sede sede) { this.sede = sede; }

    public Administrador getAdministrador() { return administrador; }
    public void setAdministrador(Administrador administrador) { this.administrador = administrador; }

    public double getSubtotal() { return subtotal; }
    public void setSubtotal(double subtotal) { this.subtotal = subtotal; }

    public double getImpuesto() { return impuesto; }
    public void setImpuesto(double impuesto) { this.impuesto = impuesto; }

    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }

    public MetodoPago getMetodoPago() { return metodoPago; }
    public void setMetodoPago(MetodoPago metodoPago) { this.metodoPago = metodoPago; }

    public Date getFechaHora() { return fechaHora; }
    public void setFechaHora(Date fechaHora) { this.fechaHora = fechaHora; }
}
