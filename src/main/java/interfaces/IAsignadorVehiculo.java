/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfaces;

import modelo.flota.Vehiculo;
import modelo.transacciones.Pedido;
import java.util.List;
/**
 *
 * @author Camila
 */
public interface IAsignadorVehiculo {
    Vehiculo asignarVehiculo(Pedido p, List<Vehiculo> flota);
}
