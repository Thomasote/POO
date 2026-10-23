import javax.swing.*;
import java.awt.*;
import java.util.Locale;

public class VentanaNotas extends JFrame {
    private JTextField[] campos = new JTextField[5];
    private JLabel resultado = new JLabel("Ingrese las cinco notas.");
    private Notas notas;

    public VentanaNotas() {
        super("Ejercicio 8.2 - Notas");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JPanel panel = new JPanel(new GridLayout(0, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(18,18,18,18));
        for (int i=0; i<5; i++) {
            panel.add(new JLabel("Nota " + (i+1) + ":"));
            campos[i] = new JTextField(10);
            panel.add(campos[i]);
        }
        JButton calcular = new JButton("Calcular"), limpiar = new JButton("Limpiar");
        panel.add(calcular); panel.add(limpiar);
        calcular.addActionListener(e -> calcular());
        limpiar.addActionListener(e -> {
            for (JTextField campo : campos) campo.setText("");
            notas = null;
            resultado.setText("Ingrese las cinco notas.");
            campos[0].requestFocusInWindow();
        });
        resultado.setBorder(BorderFactory.createEmptyBorder(8,18,18,18));
        add(panel, BorderLayout.CENTER); add(resultado, BorderLayout.SOUTH);
        setSize(410,380); setLocationRelativeTo(null);
    }
    static double leerNota(String texto, int numero) {
        if (texto.trim().isEmpty()) throw new IllegalArgumentException("Falta ingresar la nota " + numero + ".");
        try {
            double valor = Double.parseDouble(texto.trim().replace(',', '.'));
            if (!Double.isFinite(valor)) throw new NumberFormatException();
            return valor;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("La nota " + numero + " debe ser numérica.");
        }
    }
    private void calcular() {
        try {
            double[] valores = new double[5];
            for (int i=0; i<5; i++) valores[i] = leerNota(campos[i].getText(), i+1);
            notas = new Notas(valores);
            resultado.setText(String.format(Locale.US,
                "<html>Promedio: %.2f<br>Desviación estándar: %.2f<br>Mayor: %.2f<br>Menor: %.2f</html>",
                notas.promedio(), notas.desviacion(), notas.mayor(), notas.menor()));
        } catch (IllegalArgumentException e) {
            notas = null;
            resultado.setText("Revise las notas ingresadas.");
            JOptionPane.showMessageDialog(this, e.getMessage(), "Revisar datos", JOptionPane.WARNING_MESSAGE);
        }
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VentanaNotas().setVisible(true));
    }
}
