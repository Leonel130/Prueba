package Ejercicio2_Interfaces;

import java.util.Date;

public class Pasajero implements Frecuencia {
    private String nombre;
    private int millasAcumuladas;
    private Date fechaUltimoViaje;

    public Pasajero(String nombre, int millasAcumuladas, Date fechaUltimoViaje) {
        this.nombre = nombre;
        this.millasAcumuladas = millasAcumuladas;
        this.fechaUltimoViaje = fechaUltimoViaje;
    }

    @Override
    public int millas() {
        return millasAcumuladas;
    }

    @Override
    public Date ultimoViaje() {
        return fechaUltimoViaje;
    }

    @Override
    public String toString() {
        return "Pasajero: " + nombre + ", Millas: " + millasAcumuladas +
               ", Último viaje: " + fechaUltimoViaje;
    }
}