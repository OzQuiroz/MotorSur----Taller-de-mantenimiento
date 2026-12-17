package com.example.motorsur.model;

public abstract class Vehiculo {
    private int id;
    private String patente;
    private String marca;
    private String modelo;
    private int anioDeFabricacion;
    private int kilometraje;
    private Propietario propietario;
    private String estado;
    protected Vehiculo() {}
    public Vehiculo(String patente, String marca, String modelo,int anioDeFabricacion ,int kilometraje, Propietario propietario){
        this.patente = patente;setMarca(marca);setModelo(modelo);setAnioDeFabricacion(anioDeFabricacion);setKilometraje(kilometraje);setPropietario(propietario);this.estado ="Recibido";
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        if (!estado.equals("Recibido") && !estado.equals("En reparación") && !estado.equals("Listo") && !estado.equals("Entregado")){
            throw new IllegalArgumentException("Estado Invalido.");
        }
        this.estado = estado;
    }

    public Propietario getPropietario() {
        return propietario;
    }

    public void setPropietario(Propietario propietario) {
        this.propietario = propietario;
    }

    public String getPatente() {
        return patente;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAnioDeFabricacion() {
        return anioDeFabricacion;
    }

    public void setAnioDeFabricacion(int anioDeFabricacion) {
        this.anioDeFabricacion = anioDeFabricacion;
    }

    public int getKilometraje() {
        return kilometraje;
    }

    public void setKilometraje(int kilometraje) {
        this.kilometraje = kilometraje;
    }
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
    public abstract double calcularCosto();
}