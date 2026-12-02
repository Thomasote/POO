public class Vendedor {
    private final String nombre, apellidos;
    private final int edad;

    Vendedor(String nombre, String apellidos, int edad) {
        verificarEdad(edad);
        this.nombre=nombre;
        this.apellidos=apellidos;
        this.edad=edad;
    }

    static void verificarEdad(int edad) {
        if (edad < 0 || edad > 120) throw new IllegalArgumentException("La edad no puede ser negativa ni mayor a 120.");
        if (edad < 18) throw new IllegalArgumentException("El vendedor debe ser mayor de edad (18 años cumplidos).");
    }

    String imprimir() { return nombre + " " + apellidos + "\nEdad: " + edad + " años"; }
}
