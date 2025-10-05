package Ejercicio2_Interfaces;

import java.util.Date;

public class Main {
    public static void main(String[] args) {
        Pasajero p1 = new Pasajero("Carlos", 12000, new Date());
        Vehiculo v1 = new Vehiculo("ABC123", 20000, new Date());

        System.out.println(p1);
        System.out.println(v1);

        // También se puede tratar a ambos como "Frecuencia"
        Frecuencia f1 = p1;
        Frecuencia f2 = v1;

        System.out.println("Millas pasajero: " + f1.millas());
        System.out.println("Millas vehículo: " + f2.millas());
    }
}