package com.example.motorsur.dao;

import com.example.motorsur.model.Propietario;

import java.sql.SQLException;

public interface PropietarioDao {
    Propietario buscarPorRut(String rut) throws SQLException;
    void guardar(Propietario propietario) throws SQLException;
    boolean actualizar(Propietario propietario) throws SQLException;
}