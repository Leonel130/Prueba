package Ejercicio2_Colecciones;

public class Cronometro {
    private long inicio;
    private long fin;

    // Inicia el cronómetro
    public void empezar() {
        inicio = System.currentTimeMillis();
    }

    // Finaliza el cronómetro
    public void finalizar() {
        fin = System.currentTimeMillis();
    }

    // Reinicia los valores
    public void reset() {
        inicio = 0;
        fin = 0;
    }

    // Devuelve el tiempo transcurrido en milisegundos
    public long getTiempo() {
        return fin - inicio;
    }
}