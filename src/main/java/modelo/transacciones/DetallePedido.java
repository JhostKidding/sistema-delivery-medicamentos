/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.transacciones;

import modelo.medicamentos.Medicamento;

/**
 *
 * @author Camila
 */
public class DetallePedido {

    private Medicamento medicamento;
    private int cantidad;
    private double subtotal ;

    public DetallePedido(Medicamento medicamento, int cantidad) {
        if (medicamento== null){
            throw new IllegalArgumentException("El medicamento aparece como nulo");
        }else {
            this.medicamento = medicamento;
        }
        if (cantidad<=0){
            throw new IllegalArgumentException("La cantidad debe ser mayor a cero");
        }else {
            this.cantidad = cantidad;
        }

        calcularSubtotal ();

    }

    public DetallePedido(Medicamento medicamento, int cantidad, double subtotalGuar) {

        this (medicamento, cantidad);//Llamamos al primer construcutor
        if (Double.isNaN(subtotalGuar) //Comprueba si el valor recibido no representa un número válido
                || Double.isInfinite(subtotalGuar)
                || subtotalGuar<=0){
            throw new IllegalArgumentException("El subtotal guardado debe ser mayor que 0");

        }

        this.subtotal = subtotalGuar;
    }

    public double calcularSubtotal(){
        subtotal= medicamento.getPrecio()* cantidad;
        return subtotal;
    }

    public void aumentarCantidad (int extra){
        if (extra <=0 ){
            throw new IllegalArgumentException("La cantidad adicional debe ser mayor a 0");
        }

        cantidad+=extra;
        calcularSubtotal();
    }

    public Medicamento getMedicamento() {
        return medicamento;
    }

    public int getCantidad() {
        return cantidad;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public String toCSVFragment (){
        return medicamento.getCodigoBarra()+":" + cantidad+":"+Double.toString(subtotal);
    }

    @Override
    public String toString() {
        return cantidad +"x "+medicamento.getNombre()+" ($" + subtotal+ ")";
    }
}
