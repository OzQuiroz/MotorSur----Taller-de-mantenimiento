package com.example.motorsur.repository;

import com.example.motorsur.dao.PropietarioDao;
import com.example.motorsur.dao.PropietarioDaoImplementado;
import com.example.motorsur.dao.VehiculoDao;
import com.example.motorsur.dao.VehiculoDaoImplementado;
import com.example.motorsur.model.Propietario;
import com.example.motorsur.model.Vehiculo;

import java.sql.SQLException;
import java.util.List;

public class VehiculoRepository {
    private final VehiculoDao vehiculoDao = new VehiculoDaoImplementado();
    private final PropietarioDao propietarioDao = new PropietarioDaoImplementado();

    public void guardarVehiculo(Vehiculo vehiculo) throws SQLException {
        vehiculoDao.guardar(vehiculo);
    }
    public List<Vehiculo> listar() throws SQLException{
        return vehiculoDao.listar();
    }
    public Vehiculo buscarPorPatente(String patente) throws SQLException{
        return vehiculoDao.buscarPorPatente(patente);
    }
    public boolean actualizarVehiculo(int id, Vehiculo vehiculo) throws SQLException{
        return vehiculoDao.actualizar(id, vehiculo);
    }
    public boolean eliminar(int id) throws SQLException{
        return vehiculoDao.eliminar(id);
    }
    public int contarPorPropietario(int propietarioId) throws SQLException{
        return vehiculoDao.contarPorPropietario(propietarioId);
    }

    public Propietario buscarPorRut(String rut) throws SQLException{
        return propietarioDao.buscarPorRut(rut);
    }
    public void guardarPropietario(Propietario propietario) throws SQLException{
        propietarioDao.guardar(propietario);
    }
    public boolean actualizarPropietario(Propietario propietario) throws SQLException{
        return propietarioDao.actualizar(propietario);
    }
}
