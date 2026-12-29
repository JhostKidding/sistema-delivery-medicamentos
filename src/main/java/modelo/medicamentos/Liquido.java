/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.medicamentos;

import interfaces.IFragil;
import interfaces.IRefrigerable;

/**
 *
 * @author Jhost
 */
public class Liquido extends Medicamento implements IFragil, IRefrigerable {
    private double volumenMl;
    private boolean requiereFrio;
    private static final double TASA_IMPUESTO = 0.12;

    public Liquido(String codigoBarra, String nombre, double precio, double pesoGr, int cantidadStock, boolean requiereReceta, boolean sensibleAlClima, double volumenMl, boolean requiereFrio) {
        super(codigoBarra, nombre, precio, pesoGr, cantidadStock, requiereReceta, sensibleAlClima);
        setVolumenMl(volumenMl);
        this.requiereFrio=requiereFrio;
    }

    @Override
    public String empaquetarConCuidado() {
        return "Empaque vertical antichoque para frasco líquido (" + volumenMl + " ml) - " + getNombre();
    }

    @Override
    public String regularTemperatura(){
        if (requiereFrio){ return "Mantener cadena de frío (2 °C a 8 °C)";}
        return "Almacenar a temperatura ambiente (sin refrigeración)";
    }

    @Override
    public double calcularImpuesto() {
        return getPrecio()*TASA_IMPUESTO;
    }

    @Override
    public String getTipo() {
        return "LIQUIDO";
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
                Double.toString(volumenMl),
                Boolean.toString(requiereFrio)
        );
    }

    public void setVolumenMl(double volumenMl) {
        if (Double.isNaN(volumenMl) || Double.isInfinite(volumenMl) || volumenMl <= 0) {
            throw new IllegalArgumentException("volumenMl debe ser mayor 0");
        }
        this.volumenMl = volumenMl;
    }

    public void setRequiereFrio(boolean requiereFrio) {
        this.requiereFrio = requiereFrio;
    }
}
