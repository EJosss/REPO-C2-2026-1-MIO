package src.Interfaces;
interface Conector { void conectar(); }
class MySQL implements Conector { public void conectar() { System.out.println("Conectado a MySQL"); } }

public class Ejercicio30_Conector {
    public static void main(String[] args) {
        Conector c = new MySQL();
        c.conectar();
    }
}