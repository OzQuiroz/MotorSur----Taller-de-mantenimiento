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
    private boolean permisoVigente;
    protected Vehiculo() {}
    public Vehiculo(String patente, String marca, String modelo,int anioDeFabricacion ,int kilometraje, Propietario propietario){
        this.patente = patente;
        setMarca(marca);setModelo(modelo);setAnioDeFabricacion(anioDeFabricacion);setKilometraje(kilometraje);setPropietario(propietario);
        this.estado ="Recibido";
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        if (estado == null || !estado.equals("Recibido") && !estado.equals("En reparación") && !estado.equals("Listo") && !estado.equals("Entregado")){
            throw new IllegalArgumentException("Seleccione un estado de la lista: Recibido, En reparación, Listo o Entregado.");
        }
        this.estado = estado;
    }

    public Propietario getPropietario() {
        return propietario;
    }

    public void setPropietario(Propietario propietario) {
        if (propietario != null){
            this.propietario = propietario;
        }else {
            throw new IllegalArgumentException("Ingrese los datos del propietario (RUT, nombre completo y teléfono).");
        }

    }

    public String getPatente() {
        return patente;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        if (marca != null && !marca.isBlank()){

            this.marca = marca;
        }else {
            throw new IllegalArgumentException("La marca y el modelo son obligatorios. Escriba el texto que falta.");
        }
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        if (modelo != null && !modelo.isBlank()){
            this.modelo = modelo;
        }
        else {throw new IllegalArgumentException("La marca y el modelo son obligatorios. Escriba el texto que falta.");}
    }

    public int getAnioDeFabricacion() {
        return anioDeFabricacion;
    }

    public void setAnioDeFabricacion(int anioDeFabricacion) {
        if (anioDeFabricacion <1980 || anioDeFabricacion > java.time.Year.now().getValue()){
            throw new IllegalArgumentException("Ingrese el año como número entero, entre 1980 y el año actual.");
        }

        this.anioDeFabricacion = anioDeFabricacion;
    }

    public int getKilometraje() {
        return kilometraje;
    }

    public void setKilometraje(int kilometraje) {
        if (kilometraje >=0){
            this.kilometraje = kilometraje;
        }
        else {throw new IllegalArgumentException("Ingrese el kilometraje como número entero igual o mayor que 0.");}
    }
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
    public abstract double calcularCosto();

    public boolean isPermisoVigente() {
        return permisoVigente;
    }
    public abstract String getTipoVehiculo();

    public void setPermisoVigente(boolean permisoVigente) {
        this.permisoVigente = permisoVigente;
    }
}