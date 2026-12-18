package com.example.motorsur.model;

public class Motocicleta extends Vehiculo implements Circulable {
    private int cilindrada;
    private  String tipo;

    protected Motocicleta(){}
    public Motocicleta(String patente, String marca, String modelo, int anioDeFabricacion, int kilometraje, Propietario propietario, int cilindrada, String tipo) {
        super(patente, marca, modelo, anioDeFabricacion, kilometraje, propietario);
        if (patente==null||(!patente.matches("[A-Z]{3}[0-9]{2}"))){
            throw new IllegalArgumentException("La patente es obligatoria. Ingrésela en mayúsculas: auto y camión con 4 letras y 2 dígitos (BCDF12) o 2 letras y 4 dígitos (AB1234); motocicleta con 3 letras y 2 dígitos (BCD12).");
        }
        setCilindrada(cilindrada);setTipo(tipo);
    }

    public int getCilindrada() {
        return cilindrada;
    }

    public void setCilindrada(int cilindrada) {
        if (cilindrada < 50 || cilindrada >2000){
            throw new IllegalArgumentException("Ingrese la cilindrada como número entero, entre 50 y 2.000 cc.");
        }
        this.cilindrada = cilindrada;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        if (tipo == null || !tipo.equals("Urbana") && !tipo.equals("Deportiva") && !tipo.equals("Todoterreno")){
            throw new IllegalArgumentException("Seleccione una opción de la lista (combustible: Bencina, Diésel o Eléctrico; tipo de uso: Urbana, Deportiva o Todoterreno).");
        }
        this.tipo = tipo;
    }

    @Override
    public double calcularCosto() {
        if (cilindrada> 250){
            return 28000+7000;
        }else {
            return 28000;
        }
    }

    @Override
    public boolean permisoDeCirculacion() {
        return isPermisoVigente();
    }

    @Override
    public String getTipoVehiculo() {
        return "Motocicleta";
    }
}