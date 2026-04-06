package src.ClasesObjetosEncapsulamiento;



class Cuenta {
    private double saldo = 1000;
    public double getSaldo() { return saldo; }
}

public class Ejercicio8_Cuenta {
    public static void main(String[] args) {
        Cuenta miCuenta = new Cuenta();
        System.out.println("Saldo disponible: S/." + miCuenta.getSaldo());
    }
}