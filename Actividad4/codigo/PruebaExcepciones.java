public class PruebaExcepciones extends Formulario {
    PruebaExcepciones() {
        super("Recorrido de dos bloques try, catch y finally");
        boton("Ejecutar", () -> salida.setText(ejecutar()));
    }

    static String ejecutar() {
        StringBuilder log = new StringBuilder();
        try {
            log.append("Ingresando al primer try\n");
            int cero=0;
            int resultado = 10000 / cero;
            log.append("Después de la división: ").append(resultado);
        } catch (ArithmeticException ex) {
            log.append("División por cero\n");
        } finally {
            log.append("Ingresando al primer finally\n");
        }
        try {
            log.append("Ingresando al segundo try\n");
            Object objeto=null;
            objeto.toString();
            log.append("Imprimiendo objeto");
        } catch (ArithmeticException ex) {
            log.append("División por cero\n");
        } catch (Exception ex) {
            log.append("Ocurrió una excepción\n");
        } finally {
            log.append("Ingresando al segundo finally");
        }
        return log.toString();
    }

    public static void main(String[] args) { abrir("Prueba de excepciones", PruebaExcepciones::new); }
}
