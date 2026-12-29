/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.medicamentos;

/**
 *
 * @author Jhost
 */
public class Pastilla extends Medicamento {
    private int cantidadPorCaja;
    private double dosisMg;
    private static final double TASA_IMPUESTO = 0.0;

    public Pastilla(String codigoBarra, String nombre, double precio, double pesoGr, int cantidadStock, boolean requiereReceta, boolean sensibleAlClima, int cantidadPorCaja, double dosisMg) {
        super(codigoBarra, nombre, precio, pesoGr, cantidadStock, requiereReceta, sensibleAlClima);
        setCantidadPorCaja(cantidadPorCaja);
        setDosisMg(dosisMg);
    }


    @Override
    public double calcularImpuesto() {
        return TASA_IMPUESTO ;
    }

    @Override
    public String getTipo() {
        return "PASTILLA";
    }

    @Override
    public String toCSV() {
        return String.join(";",
                getTipo(),
                getCodigoBarra(),
                getNombre(),
                Double.toString(getPrecio()),
                Double.toString(getPesoGr()),
                Integer.toString(getCantidadStock()),
                Boolean.toString(isRequiereReceta()),
                Boolean.toString(isSensibleAlClima()),
                Integer.toString(cantidadPorCaja),
                Double.toString(dosisMg)
        );
    }
    public void setCantidadPorCaja(int cantidadPorCaja) {
        if (cantidadPorCaja <= 0) {
            throw new IllegalArgumentException("cantidadPorCaja debe ser mayor a 0");
        }
        this.cantidadPorCaja = cantidadPorCaja;
    }

    public void setDosisMg(double dosisMg) {
        if (Double.isNaN(dosisMg) || Double.isInfinite(dosisMg) || dosisMg <= 0) {
            throw new IllegalArgumentException("dosisMg debe ser mayor a 0");
        }
        this.dosisMg = dosisMg;
    }
}
