package com.example.motorsur.service;

import com.example.motorsur.model.Propietario;
import com.example.motorsur.model.Vehiculo;
import com.example.motorsur.repository.VehiculoRepository;

import java.sql.SQLException;
import java.util.List;

public class VehiculoService {
private  final VehiculoRepository repository = new VehiculoRepository();
public double precioMantencion(Vehiculo vehiculo) throws SQLException{
    double precioBase = vehiculo.calcularCosto();
    int canVehiculos=  repository.contarPorPropietario(vehiculo.getPropietario().getId());

    if (canVehiculos>=3){
        return precioBase * 0.9;
    }
    return precioBase;
}
    public void registrarVehiculo(Vehiculo vehiculo) throws SQLException {
        if (repository.buscarPorPatente(vehiculo.getPatente()) != null) {
            throw new IllegalArgumentException("Ya existe un vehículo con esta patente. Ingrese una patente distinta.");
        }
        vehiculo.setPropietario(obtenerPropietario(vehiculo.getPropietario()));
        repository.guardarVehiculo(vehiculo);
    }

    public Propietario buscarPropietario(String rut) throws SQLException {
        return repository.buscarPorRut(rut);
    }

    private Propietario obtenerPropietario(Propietario datos) throws SQLException {
        Propietario propietario = repository.buscarPorRut(datos.getRut());
        if (propietario == null) {
            repository.guardarPropietario(datos);
            propietario = repository.buscarPorRut(datos.getRut());
        } else if (!propietario.getNombreCompleto().equals(datos.getNombreCompleto())
                || !propietario.getTelefono().equals(datos.getTelefono())) {
            // El propietario ya existía: se conserva su id y se actualizan nombre y teléfono.
            repository.actualizarPropietario(datos);
            datos.setId(propietario.getId());
            propietario = datos;
        }
        return propietario;
    }

    public boolean actualizarVehiculo(int id, Vehiculo vehiculo) throws SQLException {
        vehiculo.setPropietario(obtenerPropietario(vehiculo.getPropietario()));
        return repository.actualizarVehiculo(id, vehiculo);
    }

    public List<Vehiculo> listar() throws SQLException {
        return repository.listar();
    }

    public boolean eliminar(int id) throws SQLException {
        return repository.eliminar(id);
    }


}
