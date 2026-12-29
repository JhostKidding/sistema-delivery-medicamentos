/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.flota;

import interfaces.IRefrigerable;

/**
 *
 * @author Jhost
 */
public class Camion extends Vehiculo implements IRefrigerable {
    private static final double TARIFA_BASE = 5.00;
    private static final double COSTO_POR_KM = 0.85;
    private static final double COSTO_POR_KG = 0.30;
    private static final double RECARGO_REFRIGERACION = 2.50;

    private double volumenM3;
    private boolean refrigeracionActiva;

    public Camion(String placa,String modelo, double capacidadKg, double volumenM3, boolean refrigeracionActiva) {
        super(placa,modelo,capacidadKg);
        setVolumenM3(volumenM3);
        this.refrigeracionActiva = refrigeracionActiva;
    }

    public double getVolumenM3() { return volumenM3; }
    public boolean isRefrigeracionActiva() { return refrigeracionActiva; }

    public void setVolumenM3(double volumenM3) {
        if (Double.isNaN(volumenM3) || Double.isInfinite(volumenM3) || volumenM3 <= 0) {
            throw new IllegalArgumentException("volumenM3 debe ser > 0");
        }
        this.volumenM3 = volumenM3;
    }

    public void setRefrigeracionActiva(boolean refrigeracionActiva) {
        this.refrigeracionActiva = refrigeracionActiva;
    }

    @Override
    public String getTipoVehiculo() {
        return "CAMION";
    }

    @Override
    public double calcularCostoEnvio(double distancia, double pesoKg) {
        validarParametrosEnvio(distancia, pesoKg);
        double costo = TARIFA_BASE + (distancia * COSTO_POR_KM) + (pesoKg * COSTO_POR_KG);
        return refrigeracionActiva ? costo + RECARGO_REFRIGERACION : costo;
    }

    @Override
    public boolean ofreceProteccionClimatica() {
        return refrigeracionActiva;
    }

    public String regularTemperatura() {
        if (refrigeracionActiva) {
            return "Refrigeración activa (2 °C a 8 °C) en camión " + getPlaca();
        }
        return "Camión sin refrigeración activa: transporte a temperatura ambiente";
    }

    @Override
    public String toCSV() {
        return String.join(";",
                getTipoVehiculo(),
                getPlaca(),
                Double.toString(getCapacidadKg()),
                Boolean.toString(isDisponible()),
                Double.toString(volumenM3),
                Boolean.toString(refrigeracionActiva)
        );
    }
}
