package com.foodcore.model.facturacion;

import com.foodcore.model.sede.Sede;
import com.foodcore.model.usuario.Administrador;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class CierreCaja {

    private int id;
    private Sede sede;
    private Administrador administrador;
    private Date fechaApertura;
    private Date fechaCierre;
    private double totalVentas;
    private int totalFacturas;
    private List<Factura> facturas;

    public CierreCaja() {
        this.facturas = new ArrayList<>();
        this.fechaApertura = new Date();
    }

    public CierreCaja(int id, Sede sede, Administrador administrador) {
        this.id = id;
        this.sede = sede;
        this.administrador = administrador;
        this.facturas = new ArrayList<>();
        this.fechaApertura = new Date();
    }

    public void abrir() {
        this.fechaApertura = new Date();
    }

    public void cerrar() {
        this.fechaCierre = new Date();
        this.totalFacturas = facturas.size();
        this.totalVentas = calcularTotalVentas();
    }

    public double calcularTotalVentas() {
        double total = 0;
        for (Factura f : facturas) {
            total += f.getTotal();
        }
        return total;
    }

    public String getResumen() {
        return "Cierre #" + id + " | Sede: " + sede.getNombre()
               + " | Facturas: " + totalFacturas + " | Total: $" + totalVentas;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Sede getSede() { return sede; }
    public void setSede(Sede sede) { this.sede = sede; }

    public Administrador getAdministrador() { return administrador; }
    public void setAdministrador(Administrador administrador) { this.administrador = administrador; }

    public Date getFechaApertura() { return fechaApertura; }
    public void setFechaApertura(Date fechaApertura) { this.fechaApertura = fechaApertura; }

    public Date getFechaCierre() { return fechaCierre; }
    public void setFechaCierre(Date fechaCierre) { this.fechaCierre = fechaCierre; }

    public double getTotalVentas() { return totalVentas; }
    public void setTotalVentas(double totalVentas) { this.totalVentas = totalVentas; }

    public int getTotalFacturas() { return totalFacturas; }
    public void setTotalFacturas(int totalFacturas) { this.totalFacturas = totalFacturas; }

    public List<Factura> getFacturas() { return facturas; }
    public void setFacturas(List<Factura> facturas) { this.facturas = facturas; }
}
