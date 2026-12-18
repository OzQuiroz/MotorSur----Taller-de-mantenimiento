package com.example.motorsur.model;

public class Auto extends Vehiculo implements Circulable{

    private int cantidadDePuertas;
    private String combustible;

    public Auto(int propietario_id, String patente, String marca, String modelo, int anioDeFabricacion, int kilometraje, String estado, boolean permisoVigente, int anInt, String string) {}
    public Auto(String patente,String marca, String modelo,int anioDeFabricacion, int kilometraje, Propietario propietario, int cantidadDePuertas, String combustible){
        super(patente, marca, modelo, anioDeFabricacion, kilometraje, propietario);
        if (patente==null||(!patente.matches("[A-Z]{4}[0-9]{2}")&& !patente.matches("[A-Z]{2}[0-9]{4}"))){
            throw new IllegalArgumentException("La patente es obligatoria. Ingrésela en mayúsculas: ejemplos 4 letras y 2 dígitos (BCDF12) o 2 letras y 4 dígitos (AB1234).");
        }
        setCantidadDePuertas(cantidadDePuertas); setCombustible(combustible);
    }

    public int getCantidadDePuertas() {
        return cantidadDePuertas;
    }

    public void setCantidadDePuertas(int cantidadDePuertas) {
        if (cantidadDePuertas < 2 || cantidadDePuertas>5){
            throw new IllegalArgumentException("Ingrese un número entero de puertas entre 2 y 5.");
        }
        this.cantidadDePuertas = cantidadDePuertas;
    }

    public String getCombustible() {
        return combustible;
    }

    public void setCombustible(String combustible) {
        if (!combustible.equals("Bencina") && !combustible.equals("Diésel") && !combustible.equals("Eléctrico")){
            throw new IllegalArgumentException("Seleccione una opción de la lista (combustible: Bencina, Diésel o Eléctrico).");
        }
        this.combustible = combustible;
    }

    @Override
    public boolean permisoDeCirculacion() {
        return isPermisoVigente();
    }

    @Override
    public double calcularCosto() {
        if (combustible.equals("Diésel")) {
            return 45000+12000;
        } else if (combustible.equals("Eléctrico")) {
            return 45000-10000;
        }else
            return 45000;
    }

    @Override
    public String getTipoVehiculo() {
        return "Auto";
    }
}