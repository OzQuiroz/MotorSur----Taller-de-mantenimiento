package com.example.motorsur.dao;

import com.example.motorsur.conexion.Conexion;
import com.example.motorsur.model.Auto;
import com.example.motorsur.model.Camion;
import com.example.motorsur.model.Motocicleta;
import com.example.motorsur.model.Vehiculo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Types;
import java.util.List;

public class VehiculoDaoImplementado implements VehiculoDao{

    @Override
    public void guardar(Vehiculo vehiculo) throws SQLException {
        String sql = """
                INSERT INTO vehiculo(tipo, propietario_id, patente,
                marca, modelo, anio_de_fabricacion, kilometraje,
                cantidad_de_puertas, combustible, capacidad_de_carga,
                cantidad_de_ejes, cilindrada, tipo_de_uso, estado, permiso_vigente)
                VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)
                """;

        try (Connection con = Conexion.conectar(); PreparedStatement preparado = con.prepareStatement(sql)){
            preparado.setString(1, vehiculo.getTipoVehiculo());
            preparado.setInt(2, vehiculo.getPropietario().getId());
            preparado.setString(3, vehiculo.getPatente());
            preparado.setString(4, vehiculo.getMarca());
            preparado.setString(5, vehiculo.getModelo());
            preparado.setInt(6, vehiculo.getAnioDeFabricacion());
            preparado.setInt(7, vehiculo.getKilometraje());
            preparado.setString(14, vehiculo.getEstado());
            preparado.setBoolean(15, vehiculo.isPermisoVigente());

            if(vehiculo instanceof Auto){
                Auto auto = (Auto) vehiculo;
                preparado.setInt(8, auto.getCantidadDePuertas());
                preparado.setString(9, auto.getCombustible());

                preparado.setNull(10, Types.DECIMAL);
                preparado.setNull(11,Types.NUMERIC);
                preparado.setNull(12,Types.NUMERIC);
                preparado.setNull(13, Types.VARCHAR);
                
            } else if (vehiculo instanceof Camion) {
                Camion camion = (Camion) vehiculo;
                preparado.setNull(8, Types.NUMERIC);
                preparado.setNull(9, Types.VARCHAR);

                preparado.setDouble(10, camion.getCapacidadDeCarga());
                preparado.setInt(11, camion.getCantidadDeEjes());

                preparado.setNull(12, Types.NUMERIC);
                preparado.setNull(13, Types.VARCHAR);
            } else {
                Motocicleta motocicleta = (Motocicleta) vehiculo;
                preparado.setNull(8, Types.NUMERIC);
                preparado.setNull(9, Types.VARCHAR);
                preparado.setNull(10, Types.DECIMAL);
                preparado.setNull(11, Types.NUMERIC);

                preparado.setInt(12, motocicleta.getCilindrada());
                preparado.setString(13, motocicleta.getTipo());


            }
            preparado.executeUpdate();
        }



    }

    @Override
    public List<Vehiculo> listar() throws SQLException {
        return List.of();
    }

    @Override
    public Vehiculo buscarPorPatente(String patente) throws SQLException {
        return null;
    }

    @Override
    public boolean actualizar(int id, Vehiculo vehiculo) throws SQLException {
        return false;
    }

    @Override
    public boolean eliminar(int id) throws SQLException {
        return false;
    }

    @Override
    public int contarPorPropietario(int idPropietario) throws SQLException {
        return 0;
    }
}