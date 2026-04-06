package src.ClasesObjetosEncapsulamiento;


class Usuario {
    private String nombre = "Paola";
    public String getNombre() { return nombre; }
}

public class Ejercicio9_Usuario {
    public static void main(String[] args) {
        Usuario user = new Usuario();
        System.out.println("Usuario activo: " + user.getNombre());
    }
}