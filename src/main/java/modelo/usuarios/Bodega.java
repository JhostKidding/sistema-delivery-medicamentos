/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.usuarios;
import modelo.medicamentos.Medicamento;
import registros.StockBodega;

/**
 *
 * @author Camila
 */

public class Bodega extends Usuario {

    private String turnoLaboral;

    public Bodega(String idUsuario, String nombre, String correo,
                  String contrasena, boolean activo,
                  String turnoLaboral) {

        super(idUsuario, nombre, correo, contrasena, activo);

        if (turnoLaboral == null || turnoLaboral.trim().isEmpty()
                || turnoLaboral.contains(";")
                || turnoLaboral.contains("\n")
                || turnoLaboral.contains("\r")) {
            throw new IllegalArgumentException("El turno laboral no es válido");
        }

        this.turnoLaboral = turnoLaboral.trim();
    }

    public void ingresarMedicamentoStock(Medicamento m, StockBodega stock) {

        if (!isActivo()) {
            throw new IllegalStateException("El usuario de bodega no está activo");
        }

        if (m == null) {
            throw new IllegalArgumentException("El medicamento no puede ser nulo");
        }

        if (stock == null) {
            throw new IllegalArgumentException("El stock no puede ser nulo");
        }

        stock.ingresarMedicamento(m);
    }
    public String getTurnoLaboral() {
        return turnoLaboral;
    }
    public void setTurnoLaboral(String turnoLaboral) {

        if (turnoLaboral == null || turnoLaboral.trim().isEmpty()
                || turnoLaboral.contains(";")
                || turnoLaboral.contains("\n")
                || turnoLaboral.contains("\r")) {
            throw new IllegalArgumentException("El turno laboral no es válido");
        }

        this.turnoLaboral = turnoLaboral.trim();
    }
    @Override
    public String getRol() {
        return "BODEGA";
    }
    @Override
    public String toCSV() {
        return "BODEGA;"
                + getIdUsuario() + ";"
                + getNombre() + ";"
                + getCorreo() + ";"
                + getContrasena() + ";"
                + Boolean.toString(isActivo()) + ";"
                + turnoLaboral;
    }


}

