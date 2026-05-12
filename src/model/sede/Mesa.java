package com.foodcore.model.sede;

public class Mesa {

    private int id;
    private int numero;
    private int capacidad;
    private EstadoMesa estado;
    private Sede sede;

    public Mesa() {
        this.estado = EstadoMesa.DISPONIBLE;
    }

    public Mesa(int id, int numero, int capacidad, Sede sede) {
        this.id = id;
        this.numero = numero;
        this.capacidad = capacidad;
        this.sede = sede;
        this.estado = EstadoMesa.DISPONIBLE;
    }

    public void ocupar() {
        this.estado = EstadoMesa.OCUPADA;
    }

    public void liberar() {
        this.estado = EstadoMesa.DISPONIBLE;
    }

    public boolean estaDisponible() {
        return this.estado == EstadoMesa.DISPONIBLE;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getNumero() { return numero; }
    public void setNumero(int numero) { this.numero = numero; }

    public int getCapacidad() { return capacidad; }
    public void setCapacidad(int capacidad) { this.capacidad = capacidad; }

    public EstadoMesa getEstado() { return estado; }
    public void setEstado(EstadoMesa estado) { this.estado = estado; }

    public Sede getSede() { return sede; }
    public void setSede(Sede sede) { this.sede = sede; }

    @Override
    public String toString() {
        return "Mesa " + numero + " [" + estado + "]";
    }
}
