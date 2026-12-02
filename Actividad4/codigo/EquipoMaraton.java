import java.util.ArrayList;

class Programador {
    final String nombre, apellidos;
    Programador(String nombre, String apellidos) {
        this.nombre=validar(nombre);
        this.apellidos=validar(apellidos);
    }

    static String validar(String texto) {
        texto=texto.trim();
        if (texto.length() >= 20 || !texto.matches("[\\p{L}]+(?: [\\p{L}]+)*"))
            throw new IllegalArgumentException("Nombre y apellidos deben contener solo letras y espacios, de 1 a 19 caracteres.");
        return texto;
    }
}

public class EquipoMaraton {
    final String nombre, universidad, lenguaje;
    final int cupos;
    final ArrayList<Programador> miembros = new ArrayList<>();

    EquipoMaraton(String nombre, String universidad, String lenguaje, int cupos) {
        if (cupos < 2 || cupos > 3) throw new IllegalArgumentException("Elige un tamaño de 2 o 3.");
        this.nombre=nombre;
        this.universidad=universidad;
        this.lenguaje=lenguaje;
        this.cupos=cupos;
    }

    boolean completo() { return miembros.size() == cupos; }

    void agregar(String nombre, String apellidos) {
        if (completo()) throw new IllegalArgumentException("El equipo ya está completo.");
        miembros.add(new Programador(nombre,apellidos));
    }
}
