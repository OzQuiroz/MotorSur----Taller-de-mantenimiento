package com.example.motorsur.model;

public class Camion extends Vehiculo implements Circulable {
    private Double capacidadDeCarga;
    private int cantidadDeEjes;

    protected Camion() { }
    public Camion(String patente, String marca, String modelo,int anioDeFabricacion, int kilometraje,Propietario propietario, Double capacidadDeCarga, int cantidadDeEjes){
        super(patente, marca, modelo, anioDeFabricacion, kilometraje, propietario);
        setCapacidadDeCarga(capacidadDeCarga);setCantidadDeEjes(cantidadDeEjes);
    }

    public Double getCapacidadDeCarga() {
        return capacidadDeCarga;
    }

    public void setCapacidadDeCarga(Double capacidadDeCarga) {
        if (capacidadDeCarga <= 0 || capacidadDeCarga > 45){
            throw new IllegalArgumentException("Ingrese una capacidad de carga mayor que 0 y de hasta 45 toneladas.");
        }
        this.capacidadDeCarga = capacidadDeCarga;
    }

    public int getCantidadDeEjes() {
        return cantidadDeEjes;
    }

    public void setCantidadDeEjes(int cantidadDeEjes) {
        if (cantidadDeEjes<2||cantidadDeEjes>6){
            throw new IllegalArgumentException("Ingrese un número entero de ejes entre 2 y 6.");
        }
        this.cantidadDeEjes = cantidadDeEjes;
    }

    @Override
    public boolean permisoDeCirculacion() {
        return false;
    }

    @Override
    public double calcularCosto() {
        return 80000+(15000*cantidadDeEjes);
    }
}
