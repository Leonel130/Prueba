package Ejercicio1_Interfaces;

public class ReproductorMultimedia implements VideoClip {

    private boolean reproduciendo;

    @Override
    public void play() {
        reproduciendo = true;
        System.out.println("▶ Reproduciendo video...");
    }

    @Override
    public void bucle() {
        reproduciendo = true;
        System.out.println("🔁 Reproduciendo video en bucle infinito...");
    }

    @Override
    public void stop() {
        reproduciendo = false;
        System.out.println("⏹ Reproducción detenida.");
    }

    // Método extra para saber si está reproduciendo
    public boolean isReproduciendo() {
        return reproduciendo;
    }

    public static void main(String[] args) {
        ReproductorMultimedia r = new ReproductorMultimedia();

        r.play();
        r.bucle();
        r.stop();
    }
}