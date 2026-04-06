package src.herencia;
class Animal { void comer() { System.out.println("Alimentándose..."); } }
class Perro extends Animal { void ladrar() { System.out.println("¡Guau!"); } }

public class Ejercicio11_Herencia {
    public static void main(String[] args) {
        Perro miPerro = new Perro();
        miPerro.comer();
        miPerro.ladrar();
    }
}