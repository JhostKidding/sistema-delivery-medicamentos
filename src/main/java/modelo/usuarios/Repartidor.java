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
public class Repartidor extends Usuario{

    private String licenciaCOnducir;
    private boolean enRuta;
    private List<Pedido> pedidosAsignados;

    public Repartidor(String idUsuario,String nombre,String correo,
                      String contraseña,boolean activo, String licenciaCOnducir){
        super (idUsuario,nombre,correo,contraseña,activo);
        if (licenciaCOnducir==null || licenciaCOnducir.trim().isEmpty()
        || licenciaCOnducir.contains(";")|| licenciaCOnducir.contains ("\n")||
                licenciaCOnducir.contains("\r")){
            throw new IllegalArgumentException("La licencia de conducir no es válida");
        }
        this.licenciaCOnducir=licenciaCOnducir.trim();
        this.enRuta=false;
        this.pedidosAsignados=new ArrayList<>();
    }
    public void asignarPedido(Pedido p) {

        if (p == null) {
            throw new IllegalArgumentException("El pedido no puede ser nulo");
        }

        if (!isActivo()) {
            throw new IllegalStateException("El repartidor no está activo");
        }

        if (!pedidosAsignados.contains(p)) {
            pedidosAsignados.add(p);
        }

        enRuta = true;
    }
    public boolean isEnRuta() {
        return enRuta;
    }
    public void restaurarPedidoAsignado(Pedido p) {

        if (p == null) {
            throw new IllegalArgumentException("El pedido no puede ser nulo");
        }

        if (!pedidosAsignados.contains(p)) {
            pedidosAsignados.add(p);
        }

    }
    public boolean actualizarEstadoEntrega(Pedido p, String nuevoEstado) {

        if (p == null) {
            throw new IllegalArgumentException("El pedido no puede ser nulo");
        }

        if (!pedidosAsignados.contains(p)) {
            throw new IllegalStateException("Este pedido no está asignado al repartidor");
        }

        p.cambiarEstado(nuevoEstado);

        if (nuevoEstado.equals("ENTREGADO")) {
            enRuta = false;
        } else if (nuevoEstado.equals("EN_RUTA")) {
            enRuta = true;
        }

        return true;
    }

    public String getLicenciaCOnducir() {
        return licenciaCOnducir;
    }
    public void setLicenciaConducir(String licenciaConducir) {

        if (licenciaConducir == null || licenciaConducir.trim().isEmpty()
                || licenciaConducir.contains(";")
                || licenciaConducir.contains("\n")
                || licenciaConducir.contains("\r")) {
            throw new IllegalArgumentException("La licencia de conducir no es válida");
        }

        this.licenciaCOnducir = licenciaConducir.trim();
    }

    public void setEnRuta(boolean enRuta) {
        this.enRuta = enRuta;
    }
    public List<Pedido> getPedidosAsignados() {
        return Collections.unmodifiableList(pedidosAsignados);
    }
    @Override
    public String getRol() {
        return "REPARTIDOR";
    }
    @Override
    public String toCSV() {
        return "REPARTIDOR;"
                + getIdUsuario() + ";"
                + getNombre() + ";"
                + getCorreo() + ";"
                + getContrasena() + ";"
                + Boolean.toString(isActivo()) + ";"
                + licenciaCOnducir + ";"
                + Boolean.toString(enRuta);
    }

}
