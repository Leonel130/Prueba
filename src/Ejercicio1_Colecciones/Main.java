package Ejercicio1_Colecciones;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        ArrayList<Integer> numeros = new ArrayList<>();
        Random random = new Random();

        // Llenamos la colección con 1000 números aleatorios
        for (int i = 0; i < 1000; i++) {
            numeros.add(random.nextInt(10000)); // valores entre 0 y 9999
        }

        // Encontramos el valor máximo y mínimo con Collections
        int max = Collections.max(numeros);
        int min = Collections.min(numeros);

        // Para obtener la posición (índice) usamos indexOf
        int posMax = numeros.indexOf(max);
        int posMin = numeros.indexOf(min);

        // Mostramos resultados
        System.out.println("Número más alto: " + max + " en la posición " + posMax);
        System.out.println("Número más bajo: " + min + " en la posición " + posMin);
    }
}