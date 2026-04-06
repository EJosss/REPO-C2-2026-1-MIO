package src.ClasesAbstractas;
abstract class Documento { abstract void imprimir(); }
class PDF extends Documento { void imprimir() { System.out.println("Imprimiendo PDF..."); } }

public class Ejercicio26_Documento {
    public static void main(String[] args) {
        Documento doc = new PDF();
        doc.imprimir();
    }
}