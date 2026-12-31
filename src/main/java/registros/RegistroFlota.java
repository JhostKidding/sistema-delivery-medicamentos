/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package registros;

import modelo.flota.Vehiculo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 *
 * @author Camila
 */
public class RegistroFlota {

    private List<Vehiculo> vehiculos = new ArrayList<>();
    public boolean agregarVehiculo(Vehiculo v) {

        if (v == null) {
            throw new IllegalArgumentException("El vehículo no puede ser nulo");
        }

        if (buscarPorPlaca(v.getPlaca()) != null) {
            throw new IllegalArgumentException("Placa duplicada");
        }

        vehiculos.add(v);

        return true;
    }
    public boolean eliminarVehiculo(String placa) {

        Vehiculo v = buscarPorPlaca(placa);

        if (v == null) {
            throw new IllegalArgumentException("El vehículo no existe");
        }

        if (!v.isDisponible()) {
            throw new IllegalStateException("No se puede eliminar un vehículo en ruta");
        }

        vehiculos.remove(v);

        return true;
    }
    public Vehiculo buscarPorPlaca(String placa) {

        if (placa == null || placa.trim().isEmpty()) {
            return null;
        }

        for (Vehiculo v : vehiculos) {
            if (v.getPlaca().equalsIgnoreCase(placa.trim())) {
                return v;
            }
        }

        return null;
    }
    public List<Vehiculo> obtenerVehiculosDisponibles() {

        List<Vehiculo> disponibles = new ArrayList<>();

        for (Vehiculo v : vehiculos) {
            if (v.isDisponible()) {
                disponibles.add(v);
            }
        }

        return disponibles;
    }

    public List<Vehiculo> obtenerTodos() {
        return Collections.unmodifiableList(vehiculos);
    }
}
