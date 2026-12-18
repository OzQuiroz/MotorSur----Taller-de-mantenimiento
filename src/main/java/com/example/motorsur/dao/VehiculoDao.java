package com.example.motorsur.dao;

import com.example.motorsur.model.Vehiculo;

import java.sql.SQLException;
import java.util.List;

public interface VehiculoDao {
    void guardar(Vehiculo vehiculo) throws SQLException;
    List<Vehiculo> listar() throws SQLException;
    Vehiculo buscarPorPatente(String patente) throws SQLException;
    boolean actualizar(int id, Vehiculo vehiculo) throws SQLException;
    boolean eliminar(int id) throws SQLException;
    int contarPorPropietario(int idPropietario) throws SQLException;
}
