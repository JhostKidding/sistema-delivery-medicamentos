/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.usuarios;

import java.util.Objects;

/**
 *
 * @author Jhost
 */
public abstract class Usuario {
    private final String idUsuario;
    private String nombre;
    private String correo;
    private String contrasena;
    private boolean activo;

    protected Usuario(String idUsuario, String nombre, String correo, String contrasena, boolean activo) {
        this.idUsuario = validarTexto(idUsuario, "idUsuario").trim();
        this.nombre = validarTexto(nombre, "nombre").trim();
        this.correo = validarCorreo(correo);
        this.contrasena = validarContrasena(contrasena);
        this.activo = activo;
    }

    protected static String validarTexto(String valor, String campo) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException(campo + " no puede ser nulo ni vacío");
        }
        if (valor.indexOf(';') >= 0 || valor.indexOf('\n') >= 0 || valor.indexOf('\r') >= 0) {
            throw new IllegalArgumentException(campo + " contiene caracteres no permitidos");
        }
        return valor;
    }

    private static String validarCorreo(String correo) {
        String limpio = validarTexto(correo, "correo").trim().toLowerCase();
        if (limpio.indexOf(' ') >= 0) {
            throw new IllegalArgumentException("correo no puede contener espacios");
        }
        int arroba = limpio.indexOf('@');
        int puntoDespues = limpio.indexOf('.', arroba + 1);
        if (arroba <= 0 || puntoDespues <= arroba + 1 || puntoDespues == limpio.length() - 1) {
            throw new IllegalArgumentException("correo no tiene un formato válido");
        }
        return limpio;
    }

    private static String validarContrasena(String contrasena) {
        String validada = validarTexto(contrasena, "contrasena");
        if (validada.length() < 4) {
            throw new IllegalArgumentException("contrasena debe tener al menos 4 caracteres");
        }
        return validada;
    }

    public String getIdUsuario() {
        return idUsuario;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public String getContrasena() {
        return contrasena;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setNombre(String nombre) {
        this.nombre = validarTexto(nombre, "nombre").trim();
    }

    public void setCorreo(String correo) {
        this.correo = validarCorreo(correo);
    }

    public void setContrasena(String contrasena) {
        this.contrasena = validarContrasena(contrasena);
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public boolean iniciarSesion(String correo, String contrasena) {
        if (correo == null || contrasena == null) {
            return false;
        }
        return this.activo
                && this.correo.equalsIgnoreCase(correo.trim())
                && this.contrasena.equals(contrasena);
    }

    /**
     * El cierre real de sesión lo gestiona SistemaDeliveryMedicamentos
     * limpiando usuarioActivo = null.
     */
    public void cerrarSesion() {
    }

    public abstract String getRol();

    public abstract String toCSV();

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Usuario that)) return false;
        return idUsuario.equals(that.idUsuario);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idUsuario);
    }

    @Override
    public String toString() {
        return nombre + " (" + getRol() + ")";
    }
}