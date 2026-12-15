package com.example.motorsur.model;

public class Vehiculo {
    private int id;
    private String patente;
    private String marca;
    private int cilindrada;
    private int peso_estimado;

    protected Vehiculo() { }
    public  Vehiculo(String patente, String marca, int cilindrada, int peso_estimado){
        setPatente(patente); setMarca(marca); setCilindrada(cilindrada);setPeso_estimado(peso_estimado);
    }

    public String getPatente() {return patente;}

    public void setPatente(String patente) {
        this.patente = patente;
    }

    public String getMarca() {return marca;}

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public int getCilindrada() {return cilindrada;}

    public void setCilindrada(int cilindrada) {
        this.cilindrada = cilindrada;
    }

    public int getPeso_estimado() {return peso_estimado;}

    public void setPeso_estimado(int peso_estimado) {
        this.peso_estimado = peso_estimado;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}
