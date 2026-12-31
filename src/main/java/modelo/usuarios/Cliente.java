/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.usuarios;

import modelo.transacciones.Pedido;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 *
 * @author Camila
 */
public class Cliente extends Usuario{
    private String direccionEntrega;
    private String metodoPago;
    private List<Pedido> historialPedidos;

    public Cliente(String idUsuario, String nombre, String correo,
                   String contrasena, boolean activo,
                   String direccionEntrega, String metodoPago) {

        super(idUsuario, nombre, correo, contrasena, activo);

        if (direccionEntrega == null || direccionEntrega.trim().isEmpty()
                || direccionEntrega.contains(";")
                || direccionEntrega.contains("\n")
                || direccionEntrega.contains("\r")) {
            throw new IllegalArgumentException("La dirección de entrega no es válida");
        }

        if (metodoPago == null || metodoPago.trim().isEmpty()
                || metodoPago.contains(";")
                || metodoPago.contains("\n")
                || metodoPago.contains("\r")) {
            throw new IllegalArgumentException("El método de pago no es válido");
        }

        this.direccionEntrega = direccionEntrega.trim();
        this.metodoPago = metodoPago.trim();
        this.historialPedidos = new ArrayList<>();
    }
    public Pedido realizarPedido(String idPedido, double distanciaKm){
        if(!isActivo()){
            throw new IllegalStateException("El cliente no esta activo");
        }
        return new Pedido(idPedido,distanciaKm,this);
    }

    public void registrarPedidoEnHistorial(Pedido p) {

        if (p == null) {
            throw new IllegalArgumentException("El pedido no puede ser nulo");
        }

        if (!this.equals(p.getCliente())) {
            throw new IllegalArgumentException("El pedido no pertenece a este cliente");
        }

        if (!historialPedidos.contains(p)) {
            historialPedidos.add(p);
        }
    }

    public String getDireccionEntrega() {
        return direccionEntrega;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public List<Pedido> getHistorialPedidos() {
        return Collections.unmodifiableList(historialPedidos);
    }

    @Override
    public String getRol() {
        return "CLIENTE";
    }

    @Override
    public String toCSV() {
        return "CLIENTE;"
                + getIdUsuario() + ";"
                + getNombre() + ";"
                + getCorreo() + ";"
                + getContrasena() + ";"
                + Boolean.toString(isActivo()) + ";"
                + direccionEntrega + ";"
                + metodoPago;
    }

}
