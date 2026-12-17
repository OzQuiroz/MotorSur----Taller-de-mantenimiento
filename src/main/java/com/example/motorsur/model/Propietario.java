package com.example.motorsur.model;

public class Propietario {

    private int id;
    private String rut;
    private String nombreCompleto;
    private String telefono;

    protected Propietario() {}
    public Propietario(String rut, String nombreCompleto, String telefono){

    setRut(rut);setNombreCompleto(nombreCompleto);setTelefono(telefono);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        if (rut == null || (!rut.matches("[0-9]{7,8}[-]{1}[0-9K]{1}"))){
            throw new IllegalArgumentException("Ingrese el RUT con guión y dígito verificador, por ejemplo 12345678-K.");
        }
        this.rut = rut;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        if (nombreCompleto != null && !nombreCompleto.isBlank()) {
            this.nombreCompleto = nombreCompleto;
        } else {
            throw new IllegalArgumentException("Escriba el nombre completo del propietario.");
        }
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        if (telefono == null || !telefono.matches("[0-9]{9}")){
            throw new IllegalArgumentException("Ingrese un teléfono de 9 dígitos, sólo números (ejemplo: 912345678).");
        }
        this.telefono = telefono;
    }
}
