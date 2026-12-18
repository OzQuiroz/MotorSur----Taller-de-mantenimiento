package com.example.motorsur.model;

public class Camion extends Vehiculo implements Circulable {
    private Double capacidadDeCarga;
    private int cantidadDeEjes;

    protected Camion(int propietario_id, String patente, String marca, String modelo, int anioDeFabricacion, int kilometraje, String estado, boolean permisoVigente, double aDouble, int anInt) { }
    public Camion(String patente, String marca, String modelo,int anioDeFabricacion, int kilometraje,Propietario propietario, Double capacidadDeCarga, int cantidadDeEjes){
        super(patente, marca, modelo, anioDeFabricacion, kilometraje, propietario);
        if (patente==null||(!patente.matches("[A-Z]{4}[0-9]{2}")&& !patente.matches("[A-Z]{2}[0-9]{4}"))){
            throw new IllegalArgumentException("La patente es obligatoria. Ingrésela en mayúsculas: ejemplos 4 letras y 2 dígitos (BCDF12) o 2 letras y 4 dígitos (AB1234).");
        }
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
        return isPermisoVigente();
    }

    @Override
    public double calcularCosto() {
        return 80000+(15000*cantidadDeEjes);
    }

    @Override
    public String getTipoVehiculo() {
        return "Camion";
    }
}
