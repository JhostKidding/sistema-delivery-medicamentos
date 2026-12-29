/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.flota;

/**
 *
 * @author Jhost
 */
public class Camioneta extends Vehiculo {
    private boolean tieneCobertor;

    public Camioneta(String placa, String modelo, double capacidadKg, boolean tieneCobertor) {
        super(placa, modelo, capacidadKg);
        this.tieneCobertor = tieneCobertor;
    }

    public boolean isTieneCobertor() {
        return tieneCobertor;
    }

    public void setTieneCobertor(boolean tieneCobertor) {
        this.tieneCobertor = tieneCobertor;
    }

    @Override
    public double calcularCostoEnvio(double distancia, double pesoKg) {
        validarParametrosEnvio(distancia, pesoKg);
        return 3.00 + (distancia * 0.55) + (pesoKg * 0.20);
    }

    @Override
    public boolean ofreceProteccionClimatica() {
        return tieneCobertor;
    }

    @Override
    public String getTipoVehiculo() {
        return "CAMIONETA";
    }

    @Override
    public String toCSV() {
        return String.join(";",
                getTipoVehiculo(),
                getPlaca(),
                Double.toString(getCapacidadKg()),
                Boolean.toString(isDisponible()),
                Boolean.toString(tieneCobertor)
        );
    }
}
