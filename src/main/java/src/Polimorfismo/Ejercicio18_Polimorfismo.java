package src.Polimorfismo;

class Mascota { void emitirSonido() { System.out.println("Sonido..."); } }
class Gato extends Mascota { void emitirSonido() { System.out.println("Miau"); } }

public class Ejercicio18_Polimorfismo {
    public static void main(String[] args) {
        Mascota m = new Gato();
        m.emitirSonido();
    }
}