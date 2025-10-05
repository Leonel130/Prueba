package Ejercicio3_Interfaces;

public class TalkAdmin {
    public static void main(String[] args) {
        Gato gato = new Gato();
        hacerHablar(gato);
        Perro perro = new Perro();
        hacerHablar(perro);
        RelojCuCu relojCuCu = new RelojCuCu();
        hacerHablar(relojCuCu);
    }

    public static void hacerHablar(Hablador sujeto) {
        sujeto.hablar();
    }
}
