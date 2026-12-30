/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.transacciones;

import modelo.flota.Vehiculo;
import modelo.usuarios.Cliente;
import modelo.usuarios.Repartidor;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Camila
 */
public class Pedido {
    private String idPedido;
    private String estado;
    private double distanciaKm;
    private String codigoReceta;

    private Cliente cliente;
    private List<DetallePedido> detalles;

    private Vehiculo vehiculo;
    private Repartidor repartidor;
    private Factura factura;

    public Pedido(String idPedido, double distanciaKm, Cliente cliente) {

        if (idPedido== null || idPedido.trim().isEmpty()
        ||idPedido.contains(";")|| idPedido.contains("\n")
        || idPedido.contains("\r")){
            throw new IllegalArgumentException("El ID del pedido no es válido");
        }

        if (Double.isNaN(distanciaKm)||Double.isInfinite(distanciaKm)
        ||distanciaKm<=0){
            throw new IllegalArgumentException("La distancia debe ser mayor que cero");
        }

        if (cliente==null){
            throw new IllegalArgumentException("El cliente no puede ser nulo");
        }
        this.idPedido = idPedido.trim();
        this.distanciaKm = distanciaKm;
        this.cliente = cliente;


        this.estado = "PENDIENTE";
        //Un cliente crea un pedido, todavía no tiene vehículo ni repartidor asignado
        this.codigoReceta = null;
        this.detalles=new ArrayList<>();//El pedido empieza sin medicamentos, pero después podremos agregar varios

        this.vehiculo=null;
        this.repartidor=null;
        this.factura=null;

    }
}
