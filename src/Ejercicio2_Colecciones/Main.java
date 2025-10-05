package Ejercicio2_Colecciones;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        // Cantidades a probar
        int[] tamanios = {100, 1000, 10000, 100000};
        Random random = new Random();
        Cronometro cronometro = new Cronometro();

        for (int n : tamanios) {
            ArrayList<Integer> numeros = new ArrayList<>();

            // Generar n números aleatorios
            for (int i = 0; i < n; i++) {
                numeros.add(random.nextInt(1000000)); // rango 0 - 999.999
            }

            // Medir tiempo del sort()
            cronometro.reset();
            cronometro.empezar();
            Collections.sort(numeros); // Ordenamiento
            cronometro.finalizar();

            System.out.println("Ordenar " + n + " elementos demoró: " + cronometro.getTiempo() + " ms");
        }
    }
}