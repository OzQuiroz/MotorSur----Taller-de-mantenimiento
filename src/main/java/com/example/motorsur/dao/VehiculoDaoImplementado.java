package com.example.motorsur.dao;

import com.example.motorsur.conexion.Conexion;
import com.example.motorsur.model.*;

import java.sql.*;
import java.util.ArrayList;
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

    private Vehiculo leerVehiculo(ResultSet resultado) throws SQLException{
        String tipo = resultado.getString("tipo");
        int propietarioId = resultado.getInt("propietario_id");
        String patente = resultado.getString("patente");
        String marca = resultado.getString("marca");
        String modelo = resultado.getString("modelo");
        int anioDeFabricacion = resultado.getInt("anio_de_fabricacion");
        int kilometraje = resultado.getInt("kilometraje");
        Vehiculo vehiculo = null;

        Propietario propietario = new Propietario(
                resultado.getString("rut"),
                resultado.getString("nombre"),
                resultado.getString("telefono")
        );
        propietario.setId(propietarioId);

        if (tipo.equals("Auto")) {
            Auto auto = new Auto(
                    patente,
                    marca,
                    modelo,
                    anioDeFabricacion,
                    kilometraje,
                    propietario,
                    resultado.getInt("cantidad_de_puertas"),
                    resultado.getString("combustible")


            );

            vehiculo = auto;

        } else if (tipo.equals("Camion")) {
            Camion camion = new Camion(
                    patente,
                    marca,
                    modelo,
                    anioDeFabricacion,
                    kilometraje,
                    propietario,
                    resultado.getDouble("capacidad_de_carga"),
                    resultado.getInt("cantidad_de_ejes")
            );

            vehiculo= camion;

        }else {
            Motocicleta motocicleta = new Motocicleta(
                    patente,
                    marca,
                    modelo,
                    anioDeFabricacion,
                    kilometraje,
                    propietario,
                    resultado.getInt("cilindrada"),
                    resultado.getString("tipo_de_uso")
            );
            vehiculo = motocicleta;
        }
        vehiculo.setId(resultado.getInt("id"));
        vehiculo.setEstado(resultado.getString("estado"));
        vehiculo.setPermisoVigente(resultado.getBoolean("permiso_vigente"));

        return vehiculo;
    }

    @Override
    public List<Vehiculo> listar() throws SQLException {
        String sql = """
                SELECT vehiculo.id, vehiculo.tipo, vehiculo.propietario_id,
                vehiculo.patente, vehiculo.marca, vehiculo.modelo,
                vehiculo.anio_de_fabricacion, vehiculo.kilometraje,
                vehiculo.cantidad_de_puertas, vehiculo.combustible,
                vehiculo.capacidad_de_carga, vehiculo.cantidad_de_ejes,
                vehiculo.cilindrada, vehiculo.tipo_de_uso,
                vehiculo.estado, vehiculo.permiso_vigente,
                propietario.rut, propietario.nombre, propietario.telefono
                FROM vehiculo
                JOIN propietario ON vehiculo.propietario_id = propietario.id
                """;
        List<Vehiculo> vehiculos = new ArrayList<>();

        try (Connection con = Conexion.conectar(); PreparedStatement preparado = con.prepareStatement(sql);
             ResultSet resultado = preparado.executeQuery();){

            while (resultado.next()){

                vehiculos.add(leerVehiculo(resultado));

            }
        }
        return vehiculos;
    }

    @Override
    public Vehiculo buscarPorPatente(String patente) throws SQLException {
        String sql = """
                SELECT vehiculo.id, vehiculo.tipo, vehiculo.propietario_id,
                vehiculo.patente, vehiculo.marca, vehiculo.modelo,
                vehiculo.anio_de_fabricacion, vehiculo.kilometraje,
                vehiculo.cantidad_de_puertas, vehiculo.combustible,
                vehiculo.capacidad_de_carga, vehiculo.cantidad_de_ejes,
                vehiculo.cilindrada, vehiculo.tipo_de_uso,
                vehiculo.estado, vehiculo.permiso_vigente,
                propietario.rut, propietario.nombre, propietario.telefono
                FROM vehiculo
                JOIN propietario ON vehiculo.propietario_id = propietario.id
                WHERE vehiculo.patente= ?
                """;
        try (Connection con = Conexion.conectar(); PreparedStatement preparado = con.prepareStatement(sql);){
            preparado.setString(1,patente);

            try (ResultSet resultado = preparado.executeQuery()) {
                if (resultado.next()){
                    return leerVehiculo(resultado);
                }
            }

        }
        return null;
    }

    @Override
    public boolean actualizar(int id, Vehiculo vehiculo) throws SQLException {
        String sql= """
                UPDATE vehiculo
                Set propietario_id = ?,marca = ?, modelo = ?, anio_de_fabricacion = ?, kilometraje = ?,
                cantidad_de_puertas = ?, combustible = ?, capacidad_de_carga = ?,
                cantidad_de_ejes = ?, cilindrada = ?, tipo_de_uso = ?, estado = ?, permiso_vigente = ?
                WHERE id = ?;
                """;
        try (Connection con = Conexion.conectar(); PreparedStatement preparado = con.prepareStatement(sql)) {
            preparado.setInt(1, vehiculo.getPropietario().getId());
            preparado.setString(2, vehiculo.getMarca());
            preparado.setString(3, vehiculo.getModelo());
            preparado.setInt(4, vehiculo.getAnioDeFabricacion());
            preparado.setInt(5, vehiculo.getKilometraje());
            preparado.setString(12, vehiculo.getEstado());
            preparado.setBoolean(13, vehiculo.isPermisoVigente());

            if (vehiculo instanceof Auto) {
                Auto auto = (Auto) vehiculo;
                preparado.setInt(6, auto.getCantidadDePuertas());
                preparado.setString(7, auto.getCombustible());

                preparado.setNull(8, Types.DECIMAL);
                preparado.setNull(9, Types.NUMERIC);
                preparado.setNull(10, Types.NUMERIC);
                preparado.setNull(11, Types.VARCHAR);

            } else if (vehiculo instanceof Camion) {
                Camion camion = (Camion) vehiculo;
                preparado.setNull(6, Types.NUMERIC);
                preparado.setNull(7, Types.VARCHAR);

                preparado.setDouble(8, camion.getCapacidadDeCarga());
                preparado.setInt(9, camion.getCantidadDeEjes());

                preparado.setNull(10, Types.NUMERIC);
                preparado.setNull(11, Types.VARCHAR);
            } else {
                Motocicleta motocicleta = (Motocicleta) vehiculo;
                preparado.setNull(6, Types.NUMERIC);
                preparado.setNull(7, Types.VARCHAR);
                preparado.setNull(8, Types.DECIMAL);
                preparado.setNull(9, Types.NUMERIC);

                preparado.setInt(10, motocicleta.getCilindrada());
                preparado.setString(11, motocicleta.getTipo());

            }
            preparado.setInt(14, id);
            return preparado.executeUpdate() > 0;
        }
    }

    @Override
    public boolean eliminar(int id) throws SQLException {
        String sql = "DELETE FROM vehiculo WHERE id= ?";
        try (Connection con = Conexion.conectar(); PreparedStatement preparado = con.prepareStatement(sql)){
            preparado.setInt(1,id);
            return preparado.executeUpdate() >0;

        }
    }

    @Override
    public int contarPorPropietario(int idPropietario) throws SQLException {
        String sql = "SELECT COUNT(*) FROM vehiculo WHERE propietario_id = ?";

        try (Connection con = Conexion.conectar(); PreparedStatement preparado = con.prepareStatement(sql)){
            preparado.setInt(1,idPropietario);

            try (ResultSet resultado = preparado.executeQuery()){
                if (resultado.next()){
                    return resultado.getInt(1);
                }
            }
        }
        return 0;
    }
}