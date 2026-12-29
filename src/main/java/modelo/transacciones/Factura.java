/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.transacciones;

import java.util.Objects;

/**
 *
 * @author Jhost
 */
public class Factura {
    private final String idFactura;
    private final String idPedido;
    private final String rucCliente;
    private final double subtotalProductos;
    private final double impuestos;
    private final double costoEnvio;
    private final double totalPagar;
    private final String fechaEmision;

    /**
     * Crea una factura inmutable.
     *
     * @param fechaEmision CalculadoraFactura deberá enviarlo en formato ISO legible
     *                     {@code yyyy-MM-dd HH:mm:ss} (sin {@code ;}).
     */
    public Factura(
            String idFactura,
            String idPedido,
            String rucCliente,
            double subtotalProductos,
            double impuestos,
            double costoEnvio,
            double totalPagar,
            String fechaEmision) {
        this.idFactura = validarTexto(idFactura, "idFactura").trim();
        this.idPedido = validarTexto(idPedido, "idPedido").trim();
        this.rucCliente = validarRuc(rucCliente);
        this.subtotalProductos = validarNoNegativo(subtotalProductos, "subtotalProductos");
        this.impuestos = validarNoNegativo(impuestos, "impuestos");
        this.costoEnvio = validarNoNegativo(costoEnvio, "costoEnvio");
        this.totalPagar = validarNoNegativo(totalPagar, "totalPagar");
        this.fechaEmision = validarTexto(fechaEmision, "fechaEmision").trim();

        double sumaEsperada = this.subtotalProductos + this.impuestos + this.costoEnvio;
        if (Math.abs(this.totalPagar - sumaEsperada) > 0.01) {
            throw new IllegalArgumentException(
                    "Total de factura inconsistente con subtotal, impuestos y envío"
            );
        }
    }

    private static String validarTexto(String valor, String campo) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException(campo + " no puede ser nulo ni vacío");
        }
        if (valor.indexOf(';') >= 0 || valor.indexOf('\n') >= 0 || valor.indexOf('\r') >= 0) {
            throw new IllegalArgumentException(campo + " contiene caracteres no permitidos");
        }
        return valor;
    }

    private static String validarRuc(String rucCliente) {
        if (rucCliente == null || rucCliente.isBlank()) {
            throw new IllegalArgumentException("rucCliente no puede ser nulo ni vacío");
        }
        String limpio = rucCliente.trim();
        if (!limpio.matches("\\d{10}|\\d{13}")) {
            throw new IllegalArgumentException(
                    "rucCliente debe contener solo dígitos y tener 10 (cédula) o 13 (RUC) caracteres"
            );
        }
        return limpio;
    }

    private static double validarNoNegativo(double valor, String campo) {
        if (Double.isNaN(valor) || Double.isInfinite(valor) || valor < 0) {
            throw new IllegalArgumentException(campo + " debe ser mayor o igual a 0");
        }
        return valor;
    }

    public String getIdFactura() {
        return idFactura;
    }

    public String getIdPedido() {
        return idPedido;
    }

    public String getRucCliente() {
        return rucCliente;
    }

    public double getSubtotalProductos() {
        return subtotalProductos;
    }

    public double getImpuestos() {
        return impuestos;
    }

    public double getCostoEnvio() {
        return costoEnvio;
    }

    public double getTotalPagar() {
        return totalPagar;
    }

    public String getFechaEmision() {
        return fechaEmision;
    }

    public String toCSV() {
        return String.join(";",
                idFactura,
                idPedido,
                rucCliente,
                Double.toString(subtotalProductos),
                Double.toString(impuestos),
                Double.toString(costoEnvio),
                Double.toString(totalPagar),
                fechaEmision
        );
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Factura that)) return false;
        return idFactura.equals(that.idFactura);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idFactura);
    }

    @Override
    public String toString() {
        return "Factura [" + idFactura + "] Pedido: " + idPedido
                + " | RUC: " + rucCliente
                + " | Total: $" + totalPagar
                + " (" + fechaEmision + ")";
    }
}
