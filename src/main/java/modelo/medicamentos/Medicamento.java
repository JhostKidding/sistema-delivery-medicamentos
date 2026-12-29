/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.medicamentos;

import java.util.Objects;

/**
 *
 * @author Jhost
 */
public abstract class Medicamento {
    String codigoBarra, nombre;
    double precio,pesoGr;
    int cantidadStock;
    boolean requiereReceta, sensibleAlClima;

    protected Medicamento(String codigoBarra, String nombre, double precio, double pesoGr, int cantidadStock, boolean requiereReceta, boolean sensibleAlClima) {
        this.codigoBarra = validarTexto(codigoBarra,"codigoBarra");
        this.nombre = validarTexto(nombre,"nombre");
        validarPositivo(precio, "precio");
        validarPositivo(pesoGr, "pesoGr");
        if (cantidadStock<0){
            throw new IllegalArgumentException("cantidadStock no puede ser negativo");
        }

        this.precio = precio;
        this.pesoGr = pesoGr;
        this.cantidadStock = cantidadStock;
        this.requiereReceta = requiereReceta;
        this.sensibleAlClima = sensibleAlClima;
    }
    protected static String validarTexto(String valor, String campo){
        if(valor== null|| valor.isBlank()){
            throw new IllegalArgumentException(campo+" no puede ser nulo ni vacio");

        }
        if (valor.indexOf(';')>=0 || valor.indexOf('\n')>=0| valor.indexOf('\r') >= 0){
            throw new IllegalArgumentException(campo+" contiene caracteres no permitidos");
        }
        return valor.trim();
    }
    private static void validarPositivo(double valor,String campo){
        if(Double.isNaN(valor)|| Double.isInfinite(valor)|| valor <=0){
            throw new IllegalArgumentException(campo+" debe ser mayor que 0");
        }

    }

    public String getCodigoBarra() {return codigoBarra;}

    public String getNombre() {return nombre;}

    public double getPrecio() {return precio;}

    public double getPesoGr() {return pesoGr;}

    public int getCantidadStock() {return cantidadStock;}

    public boolean isRequiereReceta() {return requiereReceta;}

    public boolean isSensibleAlClima() {return sensibleAlClima;}

    public void setNombre(String nombre) {
        this.nombre = validarTexto(nombre,"nombre").trim();
    }

    public void setPrecio(double precio) {
        validarPositivo(precio,"precio");
        this.precio = precio;
    }

    public void setPesoGr(double pesoGr) {
        validarPositivo(pesoGr, "pesoGr");
        this.pesoGr = pesoGr;
    }

    public void setRequiereReceta(boolean requiereReceta) {
        this.requiereReceta = requiereReceta;
    }

    public void setSensibleAlClima(boolean sensibleAlClima) {
        this.sensibleAlClima = sensibleAlClima;
    }
    public boolean reducirStock(int cant){
        if(cant<=0){
            throw new IllegalArgumentException("La canridad no puede ser menor a cero, ni cero");
        }
        if (cant>cantidadStock){
            throw new IllegalArgumentException("Stock insuficinete para "+ nombre+" Disponible: "+cantidadStock);
        }
        cantidadStock-=cant;
        return  true;
    }
    public boolean aumentarStock(int cant){
        if(cant<=0){
            throw new IllegalArgumentException("La canridad no puede ser menor a cero, ni cero");
        }
        cantidadStock+=cant;
        return true;
    }

    @Override
    public boolean equals(Object o) {
        if (this==o)return false;
        if (!(o instanceof Medicamento that)) return false;
        return codigoBarra.equalsIgnoreCase(that.codigoBarra);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(codigoBarra.toLowerCase());
    }
    @Override
    public String toString() {
        return codigoBarra + " - " + nombre + " ($" + precio + ")";
    }
    public abstract double calcularImpuesto();
    public abstract String getTipo();
    public abstract String toCSV();
}
