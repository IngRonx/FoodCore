package com.foodcore.model.sede;

import java.util.ArrayList;
import java.util.List;

public class Sede {

    private int id;
    private String nombre;
    private String direccion;
    private String telefono;
    private boolean activa;
    private List<Mesa> mesas;

    public Sede() {
        this.mesas = new ArrayList<>();
    }

    public Sede(int id, String nombre, String direccion, String telefono, boolean activa) {
        this.id = id;
        this.nombre = nombre;
        this.direccion = direccion;
        this.telefono = telefono;
        this.activa = activa;
        this.mesas = new ArrayList<>();
    }

    public List<Mesa> getMesasDisponibles() {
        List<Mesa> disponibles = new ArrayList<>();
        for (Mesa mesa : mesas) {
            if (mesa.estaDisponible()) {
                disponibles.add(mesa);
            }
        }
        return disponibles;
    }

    public List<Mesa> getMesasOcupadas() {
        List<Mesa> ocupadas = new ArrayList<>();
        for (Mesa mesa : mesas) {
            if (mesa.getEstado() == EstadoMesa.OCUPADA) {
                ocupadas.add(mesa);
            }
        }
        return ocupadas;
    }

    public void agregarMesa(Mesa mesa) {
        mesas.add(mesa);
    }

    public void eliminarMesa(Mesa mesa) {
        mesas.remove(mesa);
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public boolean isActiva() { return activa; }
    public void setActiva(boolean activa) { this.activa = activa; }

    public List<Mesa> getMesas() { return mesas; }
    public void setMesas(List<Mesa> mesas) { this.mesas = mesas; }

    @Override
    public String toString() {
        return nombre + " - " + direccion;
    }
}
