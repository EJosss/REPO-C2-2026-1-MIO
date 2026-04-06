package src.ClasesInternas;
class Carro {
    class Motor {
        void encender() { System.out.println("Motor encendido..."); }
    }
}

public class Ejercicio38_Motor {
    public static void main(String[] args) {
        Carro c = new Carro();
        Carro.Motor m = c.new Motor();
        m.encender();
    }
}