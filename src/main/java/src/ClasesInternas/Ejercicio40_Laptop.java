package src.ClasesInternas;
class Laptop {
    class Procesador {
        void procesar() { System.out.println("Procesando datos a alta velocidad..."); }
    }
}

public class Ejercicio40_Laptop {
    public static void main(String[] args) {
        Laptop lap = new Laptop();
        Laptop.Procesador cpu = lap.new Procesador();
        cpu.procesar();
    }
}