package com.example.motorsur.dao;

import com.example.motorsur.conexion.Conexion;
import com.example.motorsur.model.Propietario;
import com.example.motorsur.model.Vehiculo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PropietarioDaoImplementado implements PropietarioDao {

    @Override
    public Propietario buscarPorRut(String rut) throws SQLException {
        String sql = """
               SELECT id, rut, nombre, telefono
               FROM propietario
               WHERE rut = ?;
               """;

        try (Connection con = Conexion.conectar(); PreparedStatement preparado = con.prepareStatement(sql);){
           preparado.setString(1,rut);

           try (ResultSet resultado = preparado.executeQuery()){
               if (resultado.next()){
                   Propietario propietario = new Propietario(rut, resultado.getString("nombre"),resultado.getString("telefono"));
                   propietario.setId(resultado.getInt("id"));
                   return  propietario;
               }
           }
        }
        return null;

    }

    @Override
    public void guardar(Propietario propietario) throws SQLException {
        String sql= """
                INSERT INTO propietario (rut, nombre, telefono)
                VALUES (?,?,?)
                """;
        try (Connection con = Conexion.conectar(); PreparedStatement preparado = con.prepareStatement(sql)){
            preparado.setString(1, propietario.getRut());
            preparado.setString(2, propietario.getNombreCompleto());
            preparado.setString(3, propietario.getTelefono());

            preparado.executeUpdate();
        }
    }

    @Override
    public boolean actualizar(Propietario propietario) throws SQLException {
        String sql = """
                UPDATE propietario
                SET nombre = ?, telefono =?
                WHERE rut = ?
                """;

        try (Connection con = Conexion.conectar(); PreparedStatement preparado = con.prepareStatement(sql)) {
            preparado.setString(1, propietario.getNombreCompleto());
            preparado.setString(2, propietario.getTelefono());
            preparado.setString(3, propietario.getRut());

            int filas = preparado.executeUpdate();
            return filas > 0;

        }
    }




}
