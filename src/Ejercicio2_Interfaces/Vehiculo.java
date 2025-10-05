package Ejercicio2_Interfaces;

import java.util.Date;

public class Vehiculo implements Frecuencia {
    private String patente;
    private int kilometrosRecorridos;
    private Date fechaUltimoViaje;

    public Vehiculo(String patente, int kilometrosRecorridos, Date fechaUltimoViaje) {
        this.patente = patente;
        this.kilometrosRecorridos = kilometrosRecorridos;
        this.fechaUltimoViaje = fechaUltimoViaje;
    }

    @Override
    public int millas() {
        // convertimos km a millas (aprox 1 km = 0.621 mi)
        return (int)(kilometrosRecorridos * 0.621);
    }

    @Override
    public Date ultimoViaje() {
        return fechaUltimoViaje;
    }

    @Override
    public String toString() {
        return "Vehículo [Patente: " + patente + ", Millas recorridas: " + millas() +
               ", Último viaje: " + fechaUltimoViaje + "]";
    }
}