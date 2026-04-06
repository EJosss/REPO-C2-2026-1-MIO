package src.herencia;

class Empleado { double sueldo = 1500; }
class Gerente extends Empleado { double bono = 500; }

public class Ejercicio12_Gerente {
    public static void main(String[] args) {
        Gerente g = new Gerente();
        System.out.println("Total a pagar: S/." + (g.sueldo + g.bono));
    }
}