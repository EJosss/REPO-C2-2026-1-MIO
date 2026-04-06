package src.ClasesAbstractas;

abstract class Vehiculo { abstract void acelerar(); }
class Moto extends Vehiculo { void acelerar() { System.out.println("Moto acelerando..."); } }

public class Ejercicio23_Moto {
    public static void main(String[] args) {
        Vehiculo v = new Moto();
        v.acelerar();
    }
}