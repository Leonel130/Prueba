package Ejercicio3_Colecciones;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Producto> carrito = new ArrayList<>();

        String nombre;
        double precio;
        String continuar;

        System.out.println("=== Scanner del Supermercado ===");

        // Cargar productos hasta que el usuario decida salir
        do {
            System.out.print("Ingrese el nombre del producto: ");
            nombre = sc.nextLine();

            System.out.print("Ingrese el precio: ");
            precio = sc.nextDouble();
            sc.nextLine(); // limpiar buffer

            carrito.add(new Producto(nombre, precio));

            System.out.print("¿Desea agregar otro producto? (s/n): ");
            continuar = sc.nextLine();

        } while (continuar.equalsIgnoreCase("s"));

        // Calcular total
        double total = 0;
        for (Producto p : carrito) {
            total += p.getPrecio();
        }

        // Mostrar resultados
        System.out.println("\n=== Ticket de Compra ===");
        for (Producto p : carrito) {
            System.out.println(p);
        }
        System.out.println("TOTAL: $" + total);

        sc.close();
    }
}
