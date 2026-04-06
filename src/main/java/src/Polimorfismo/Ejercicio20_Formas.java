package src.Polimorfismo;

class Forma { void calcularArea() { System.out.println("Área base"); } }
class Cuadrado extends Forma { void calcularArea() { System.out.println("Área: Lado * Lado"); } }

public class Ejercicio20_Formas {
    public static void main(String[] args) {
        Forma f = new Cuadrado();
        f.calcularArea();
    }
}