package com.foodcore.model.pedido;

import com.foodcore.model.menu.Producto;
import com.foodcore.model.sede.Mesa;
import com.foodcore.model.usuario.Usuario;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Pedido {

    private int id;
    private Mesa mesa;
    private Usuario usuario;
    private List<DetallePedido> detalles;
    private EstadoPedido estado;
    private Date fechaHora;
    private String observaciones;

    public Pedido() {
        this.detalles = new ArrayList<>();
        this.estado = EstadoPedido.EN_ESPERA;
        this.fechaHora = new Date();
    }

    public Pedido(int id, Mesa mesa, Usuario usuario, String observaciones) {
        this.id = id;
        this.mesa = mesa;
        this.usuario = usuario;
        this.observaciones = observaciones;
        this.detalles = new ArrayList<>();
        this.estado = EstadoPedido.EN_ESPERA;
        this.fechaHora = new Date();
    }

    public void agregarProducto(Producto producto, int cantidad, String observacion) {
        DetallePedido detalle = new DetallePedido(0, this, producto, cantidad,
                                                  producto.getPrecio(), observacion);
        detalles.add(detalle);
    }

    public void eliminarProducto(DetallePedido detalle) {
        detalles.remove(detalle);
    }

    public double calcularTotal() {
        double total = 0;
        for (DetallePedido detalle : detalles) {
            total += detalle.getSubtotal();
        }
        return total;
    }

    public void cambiarEstado(EstadoPedido nuevoEstado) {
        this.estado = nuevoEstado;
    }

    public void confirmar() {
        this.estado = EstadoPedido.EN_PREPARACION;
    }

    public void cancelar() {
        this.estado = EstadoPedido.CANCELADO;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Mesa getMesa() { return mesa; }
    public void setMesa(Mesa mesa) { this.mesa = mesa; }

    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }

    public List<DetallePedido> getDetalles() { return detalles; }
    public void setDetalles(List<DetallePedido> detalles) { this.detalles = detalles; }

    public EstadoPedido getEstado() { return estado; }
    public void setEstado(EstadoPedido estado) { this.estado = estado; }

    public Date getFechaHora() { return fechaHora; }
    public void setFechaHora(Date fechaHora) { this.fechaHora = fechaHora; }

    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }
}
