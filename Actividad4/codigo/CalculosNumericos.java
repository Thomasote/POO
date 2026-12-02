public class CalculosNumericos extends Formulario {
    CalculosNumericos() {
        super("Cálculos numéricos", "Valor");
        boton("Logaritmo natural", () -> salida.setText("ln(x) = " + logaritmo(valor())));
        boton("Raíz cuadrada", () -> salida.setText("√x = " + raiz(valor())));
    }

    private double valor() {
        double x=Double.parseDouble(dato("Valor").replace(',', '.'));
        if (!Double.isFinite(x)) throw new IllegalArgumentException("Ingresa un número finito.");
        return x;
    }

    static double logaritmo(double x) {
        if (!(x > 0)) throw new ArithmeticException("El logaritmo exige un número positivo.");
        return Math.log(x);
    }

    static double raiz(double x) {
        if (!(x > 0)) throw new ArithmeticException("Este ejercicio exige un número positivo para la raíz.");
        return Math.sqrt(x);
    }

    public static void main(String[] args) { abrir("Cálculos numéricos", CalculosNumericos::new); }
}
