/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.flota;

import interfaces.IVehiculoProtegido;

import java.util.Objects;

/**
 *
 * @author Jhost
 */
public abstract class Vehiculo implements IVehiculoProtegido {
    private final String placa;
    private String modelo;
    private double capacidadKg;
    private boolean disponible;
    protected Vehiculo(String placa, String modelo, double capacidadKg) {
        this.placa = validarTexto(placa, "placa").trim().toUpperCase();
        this.modelo = validarTexto(modelo, "modelo").trim();
        validarPositivo(capacidadKg, "capacidadKg");
        this.capacidadKg = capacidadKg;
        this.disponible = true;
    }
    protected static String validarTexto(String valor , String campo){
        if(valor==null|| valor.isBlank()){
            throw new IllegalArgumentException(campo+" no puede ser nulo ni vacio");
        }
        if (valor.indexOf(';') >= 0 || valor.indexOf('\n') >= 0 || valor.indexOf('\r') >= 0) {
            throw new IllegalArgumentException(campo + " contiene caracteres no permitidos");
        }
        return valor;
    }
    private static void validarPositivo(double valor, String campo) {
        if (Double.isNaN(valor) || Double.isInfinite(valor) || valor <= 0) {
            throw new IllegalArgumentException(campo + " debe ser mayor que 0");
        }
    }

    public String getModelo() { return modelo; }
    public String getPlaca() {return placa;}
    public double getCapacidadKg() {return capacidadKg;}
    public boolean isDisponible() {return disponible;}
    public boolean verificarDisponibilidad(){return disponible;}
    public void cambiarDisponibilidad(boolean disponible){
        this.disponible = disponible;
    }
    public void setModelo(String modelo) {
        this.modelo = validarTexto(modelo, "modelo").trim();
    }

    public void setCapacidadKg(double capacidadCargaKg) {
        validarPositivo(capacidadCargaKg, "capacidadCargaKg");
        this.capacidadKg = capacidadCargaKg;
    }

    protected void validarParametrosEnvio(double distancia, double pesoKg) {
        if (Double.isNaN(distancia) || Double.isInfinite(distancia) || distancia <= 0) {
            throw new IllegalArgumentException("distancia debe ser mayor a 0");
        }
        if (Double.isNaN(pesoKg) || Double.isInfinite(pesoKg) || pesoKg <= 0) {
            throw new IllegalArgumentException("pesoKg debe ser mayor a 0");
        }
        if (pesoKg > capacidadKg) {
            throw new IllegalArgumentException(
                    "pesoKg (" + pesoKg + " kg) excede la capacidad de carga (" + capacidadKg + " kg)"
            );
        }
    }

    public abstract double calcularCostoEnvio(double distancia, double pesoKg);
    public abstract boolean ofreceProteccionClimatica();
    public abstract String getTipoVehiculo();
    public abstract String toCSV();

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Vehiculo that)) return false;
        return placa.equalsIgnoreCase(that.placa);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(placa.toUpperCase());
    }

    @Override
    public String toString() {
        return getTipoVehiculo() + " [" + placa + "] - Cap: " + capacidadKg + " kg";
    }
}

