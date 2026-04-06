package src.Interfaces;
interface Accion { void ejecutar(); }
class Guardar implements Accion { public void ejecutar() { System.out.println("Archivo guardado."); } }

public class Ejercicio28_Interface {
    public static void main(String[] args) {
        Accion a = new Guardar();
        a.ejecutar();
    }
}