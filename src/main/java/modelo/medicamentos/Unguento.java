/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.medicamentos;

/**
 *
 * @author Jhost
 */
public class Unguento extends Medicamento {
    private static final double TASA_IMPUESTO = 0.05;

    private String tipoAplicacion;

    public Unguento(
            String codigoBarra, String nombre, double precio, double pesoGr,
            int cantidadStock, boolean requiereReceta, boolean sensibleAlClima,
            String tipoAplicacion) {
        super(codigoBarra, nombre, precio, pesoGr, cantidadStock, requiereReceta, sensibleAlClima);
        setTipoAplicacion(tipoAplicacion);
    }

    public String getTipoAplicacion() { return tipoAplicacion; }

    public void setTipoAplicacion(String tipoAplicacion) {
        this.tipoAplicacion = validarTexto(tipoAplicacion, "tipoAplicacion").trim();
    }

    @Override
    public double calcularImpuesto() {
        return getPrecio() * TASA_IMPUESTO;
    }

    @Override
    public String getTipo() {
        return "UNGUENTO";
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
                tipoAplicacion
        );
    }
}
