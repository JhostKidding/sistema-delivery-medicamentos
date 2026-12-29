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
public class Motocicleta extends Vehiculo implements IRefrigerable {
    private boolean cajonTermico;

    public Motocicleta(String placa, String modelo, double capacidadKg, boolean cajonTermico) {
        super(placa, modelo, capacidadKg);
        this.cajonTermico = cajonTermico;
    }

    public boolean isCajonTermico() {
        return cajonTermico;
    }

    public void setCajonTermico(boolean cajonTermico) {
        this.cajonTermico = cajonTermico;
    }

    @Override
    public double calcularCostoEnvio(double distancia, double pesoKg) {
        validarParametrosEnvio(distancia, pesoKg);
        return 1.50 + (distancia * 0.35) + (pesoKg * 0.10);
    }

    @Override
    public boolean ofreceProteccionClimatica() {
        return cajonTermico;
    }

    @Override
    public String regularTemperatura() {
        if (cajonTermico) {
            return "Motocicleta " + getPlaca() + ": cajón térmico disponible (mantener frío en trayecto corto)";
        }
        return "Motocicleta " + getPlaca() + ": sin cajón térmico (no apta para frío)";
    }

    @Override
    public String getTipoVehiculo() {
        return "MOTOCICLETA";
    }

    @Override
    public String toCSV() {
        return String.join(";",
                getTipoVehiculo(),
                getPlaca(),
                Double.toString(getCapacidadKg()),
                Boolean.toString(isDisponible()),
                Boolean.toString(cajonTermico)
        );
    }
}
