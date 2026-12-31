/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.transacciones;

import interfaces.IFragil;
import modelo.flota.Vehiculo;
import modelo.medicamentos.Liquido;
import modelo.medicamentos.Medicamento;
import modelo.usuarios.Cliente;
import modelo.usuarios.Repartidor;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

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

    public boolean agregarDetalle (Medicamento m,int cant ){
        if (!estado.equals("PENDIENTE")){
            throw new IllegalStateException("El pedido ya no esta en pendiente");
        }
        if (m== null){
            throw new IllegalArgumentException("El medicamento no puede ser nulo ");
        }
        if (cant <=0){
            throw new IllegalArgumentException("La cantidad debe ser mayor que 0");
        }

        for (DetallePedido detalle : detalles){
            if (detalle.getMedicamento().getCodigoBarra()
                    .equalsIgnoreCase(m.getCodigoBarra())){

                int nuevaCant=detalle.getCantidad()+cant;
                if (nuevaCant>m.getCantidadStock()){
                    throw new IllegalStateException("No hay suficiente stock");
                }

                detalle.aumentarCantidad(cant);
                return true;
            }
        }

        if (cant >m.getCantidadStock()){
            throw new IllegalStateException("No hay suficiente en stock");
        }

        detalles.add(new DetallePedido(m,cant));

        return true;
    }

    public boolean quitarDetalle (String codigoBarra){
        if (!estado.equals("PENDIENTE")){
            throw new IllegalStateException("El pedido ya no esta pendiente");
        }
        if (codigoBarra==null || codigoBarra.trim().isEmpty()
        || codigoBarra.contains(";")
        || codigoBarra.contains("\n")
        || codigoBarra.contains("\r")){
            throw new IllegalArgumentException("El código de barras no es válido");
        }

        for (int i=0;i<detalles.size();i++){
            if (detalles.get(i).getMedicamento().getCodigoBarra()
                    .equalsIgnoreCase(codigoBarra.trim())){
                detalles.remove(i);
                return true;
            }
        }

        return false;
    }

    public void limpiarDetalles (){
        if (!estado.equals("PENDIENTE")){
            throw new IllegalStateException("El pedido ya no esta pendiente");
        }
        detalles.clear();
    }
    public double calcularTotal (){
        double total =0;

        for (DetallePedido detalle: detalles){
            total+=detalle.getSubtotal();
        }

        return total;
    }
    public double getPesoTotalKg (){
        double pesoTotal=0;
        for (DetallePedido detalle: detalles){
            pesoTotal+=detalle.getMedicamento().getPesoGr()*
                    detalle.getCantidad();
        }
        return pesoTotal/1000.0;
    }

    public boolean requiereFrio (){
        for (DetallePedido detalle:detalles){
            if (detalle.getMedicamento().isSensibleAlClima()){
                return true;
            }
        }
        return false;

    }

    public boolean requiereProteccionClima(){
        for (DetallePedido detalle:detalles){
            if (detalle.getMedicamento().isSensibleAlClima()){
                return true;
            }
        }
        return false;
    }

    public boolean requiereReceta(){
        for (DetallePedido detalle:detalles){
            if (detalle.getMedicamento().isRequiereReceta()){
                return true;
            }
        }
        return false;
    }

    public void establecerCodigoReceta (String codigo){
        if (codigo==null || codigo.trim().isEmpty()){
            if (requiereReceta()){
                throw new IllegalArgumentException("El pedido requiere una receta médica");
            }
            this.codigoReceta=null;
            return;
        }

        codigo = codigo.trim().toUpperCase();
        if (codigo.contains(";")|| codigo.contains("/")
        || codigo.contains("\n")|| codigo.contains("\r")){
            throw new IllegalArgumentException("El código de receta no es válido");
        }

        if (!codigo.matches("REC-[A-Z0-9]{4,10}")){
            throw new IllegalArgumentException("El código debe tener el formato REC-XXXX");
        }

        if(!requiereReceta()){
            throw new IllegalStateException("El pedido no requiere receta médica");
        }
        this.codigoReceta=codigo;
    }

    public List<String> obtenerEtiquetasEspeciales (){
        List<String> etiquetas = new ArrayList<>();
        for (DetallePedido detalle:detalles){
            Medicamento m= detalle.getMedicamento();
            if (m instanceof IFragil){
                etiquetas.add(((IFragil)m).empaquetarConCuidado());
            }

            if (m instanceof Liquido && m.isSensibleAlClima()){
               etiquetas.add(((Liquido)m).regularTemperatura()+
                       " ("+ m.getNombre()+") ");
            }

            if (m.isSensibleAlClima()){
                etiquetas.add("Proteger del clima/humedad ("+m.getNombre()+")");
            }
        }

        if (requiereReceta()){
            etiquetas.add("VERIFICAR RECETA FÍSICA: " + (codigoReceta!=null ? codigoReceta:"PENDIENTE"));
        }

        return etiquetas;
    }

    public void asignarVehiculo (Vehiculo v){
        if (!estado.equals("PENDIENTE")){
            throw new IllegalStateException("El pedido ya no esta pendiente");
        }
        if (v==null){
            throw new IllegalStateException("El vehiculo no puede ser nulo");
        }

        if (requiereProteccionClima() && !v.ofreceProteccionClimatica()) {
            throw new IllegalStateException("El vehículo no ofrece protección climática");
        }

        if (!v.isDisponible()){
            throw new IllegalStateException("El vehiculo no esta disponible");
        }
        if (getPesoTotalKg()>v.getCapacidadKg()){
            throw new IllegalStateException("El vehiclo no tiene suficiente espacio");
        }
        this.vehiculo=v;
    }

    public void asignarRepartidor (Repartidor r){
        if (r== null){
            throw new IllegalStateException("El repartidor no puede ser nulo");
        }
        if (!estado.equals("PENDIENTE")) {
            throw new IllegalStateException("El pedido ya no está pendiente");
        }
        if (!r.isActivo()){
            throw new IllegalStateException("El repartidor no esta activo");
        }

        if (r.isEnRuta()){
            throw new IllegalStateException("El repartidor ya se encuentra en ruta");
        }
        this.repartidor=r;
    }

    public void vincularFactura (Factura f){
        if (f==null){
            throw new IllegalArgumentException("La factura no puede ser nula");
        }

        if (!f.getIdPedido().equals(this.idPedido)){
            throw new IllegalArgumentException("La factura no corresponde a este pedido");
        }
        this.factura=f;
    }
    public void cambiarEstado (String nuevoEstado){
        if (nuevoEstado==null){
            throw new IllegalStateException("El nuevo estado no puede ser nulo");
        }

        if (estado.equals("PENDIENTE")&& nuevoEstado.equals("ASIGNADO")){
            if (detalles.isEmpty()){
                throw new IllegalStateException("El pedido no tiene medicamentos");
            }
            if (vehiculo ==null){
                throw new IllegalStateException("El pedido no tiene vehpiculo asignado");
            }
            if (repartidor==null){
                throw new IllegalStateException("El pedido no tiene repartidos asignado");
            }
            if (factura==null){
                throw new IllegalStateException("El pedido no tiene factura");
            }
            if (requiereReceta() && codigoReceta==null){
                throw new IllegalStateException("El pedido necesita una receta médica");
            }
            estado ="ASIGNADO";
        }else if (estado.equals("ASIGNADO") && nuevoEstado.equals("EN_RUTA")){
            estado="EN_RUTA";
        }else if (estado.equals("EN_RUTA") && nuevoEstado.equals("ENTREGADO")){
            estado="ENTREGADO";
        }else {
            throw new IllegalStateException(
                    "No se permite realizar este cambio de estado");
        }

    }
    public void restaurarDesdeCSV(
            String estdoGuar,String codigoRGuar,
            Vehiculo v,Repartidor r, Factura f){
        if (estdoGuar==null){
            throw new IllegalArgumentException("El estado guardado no puede ser nulo");
        }

        if (!estdoGuar.equals("PENDIENTE")
        && !estdoGuar.equals("ASIGNADO") &&
        !estdoGuar.equals("EN_RUTA")&& !estdoGuar.equals("ENTREGADO")){
            throw new IllegalArgumentException("El estado guardado no es válido");
        }

        this.estado=estdoGuar;
        this.codigoReceta=codigoRGuar;
        this.vehiculo=v;
        this.repartidor=r;
        this.factura=f;
    }

    public String getIdPedido() {
        return idPedido;
    }

    public String getEstado() {
        return estado;
    }

    public double getDistanciaKm() {
        return distanciaKm;
    }

    public String getCodigoReceta() {
        return codigoReceta;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public List<DetallePedido> getDetalles() {
        return new ArrayList<>(detalles);
    }

    public Vehiculo getVehiculo() {
        return vehiculo;
    }

    public Repartidor getRepartidor() {
        return repartidor;
    }

    public Factura getFactura() {
        return factura;
    }

    public String toCSV(){
        String receta =codigoReceta!=null?
                codigoReceta:"SIN_RECETA";
        String placa=vehiculo!=null ?
                vehiculo.getPlaca():"SIN_VEHICULO";
        String idRepartidor =repartidor!= null ?
                repartidor.getIdUsuario() : "SIN_REPARTIDOR";
        String idFactura = factura !=null ? factura.getIdFactura():"SIN_FACTURA";
        String detallesCSV="";

        if (detalles.isEmpty()){
            detallesCSV="SIN_DETALLES";
        }else{
            for (int i=0; i<detalles.size();i++){
                detallesCSV+= detalles.get(i).toCSVFragment();
                if(i<detalles.size()-1){
                    detallesCSV+="|";
                }
            }
        }
        return idPedido + ";"+estado+";"+Double.toString(distanciaKm)+";"+
                receta+";"+ cliente.getIdUsuario() +";"+ placa+ ";"+
                idRepartidor +";"+idFactura+";"+detallesCSV;
    }

    @Override
    public boolean equals(Object o) {
        if (this==o){
            return  true;
        }
        if (o==null || getClass() != o.getClass()){
            return false;
        }
        Pedido otro = (Pedido) o ;

        return idPedido.equals(otro.idPedido);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idPedido);
    }
}
