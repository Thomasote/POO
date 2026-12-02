public class VentanaEquipo extends Formulario {
    EquipoMaraton equipo;
    VentanaEquipo() {
        super("Inscripción a la maratón", "Equipo", "Universidad", "Lenguaje", "Tamaño", "Nombre", "Apellidos");
        boton("Crear equipo", () -> {
            if (equipo != null) throw new IllegalArgumentException("Ya creaste el equipo en esta ventana.");
            equipo = new EquipoMaraton(dato("Equipo"),dato("Universidad"),dato("Lenguaje"),Integer.parseInt(dato("Tamaño")));
            for (String campo : new String[]{"Equipo","Universidad","Lenguaje","Tamaño"}) entradas.get(campo).setEditable(false);
            mostrar();
        });
        boton("Añadir programador", () -> {
            if (equipo == null) throw new IllegalArgumentException("Primero crea el equipo.");
            equipo.agregar(dato("Nombre"),dato("Apellidos"));
            entradas.get("Nombre").setText("");
            entradas.get("Apellidos").setText("");
            mostrar();
        });
    }

    void mostrar() {
        StringBuilder texto = new StringBuilder(equipo.nombre + " · " + equipo.universidad + " · " + equipo.lenguaje);
        for (Programador p : equipo.miembros) texto.append("\n").append(p.nombre).append(" ").append(p.apellidos);
        salida.setText(texto + "\nIntegrantes: " + equipo.miembros.size() + "/" + equipo.cupos + (equipo.completo() ? " · Completo" : ""));
    }

    public static void main(String[] args) { abrir("Equipo de programación", VentanaEquipo::new); }
}
