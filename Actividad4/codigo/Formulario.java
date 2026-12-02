import javax.swing.*;
import java.awt.*;
import java.util.LinkedHashMap;

abstract class Formulario extends JPanel {
    final JPanel campos = new JPanel(new GridLayout(0,2,8,8));
    final JPanel acciones = new JPanel(new FlowLayout(FlowLayout.LEFT));
    final JTextArea salida = new JTextArea(8,44);
    final LinkedHashMap<String,JTextField> entradas = new LinkedHashMap<>();

    Formulario(String titulo, String... nombres) {
        super(new BorderLayout(8,8));
        setBorder(BorderFactory.createEmptyBorder(16,16,16,16));
        JPanel superior = new JPanel(new BorderLayout(8,8));
        superior.add(new JLabel(titulo), BorderLayout.NORTH);
        for (String nombre : nombres) {
            JTextField caja=new JTextField(18);
            entradas.put(nombre,caja);
            campos.add(new JLabel(nombre));
            campos.add(caja);
        }
        superior.add(campos,BorderLayout.CENTER);
        superior.add(acciones,BorderLayout.SOUTH);
        add(superior,BorderLayout.NORTH);
        salida.setEditable(false);
        salida.setLineWrap(true);
        salida.setWrapStyleWord(true);
        add(new JScrollPane(salida),BorderLayout.CENTER);
    }

    String dato(String nombre) {
        String valor=entradas.get(nombre).getText().trim();
        if (valor.isEmpty()) throw new IllegalArgumentException("Falta el campo " + nombre);
        return valor;
    }

    void boton(String titulo, Runnable accion) {
        JButton boton = new JButton(titulo);
        acciones.add(boton);
        boton.addActionListener(e -> {
            try { accion.run(); }
            catch (NumberFormatException ex) { salida.setText("Revisa el formato del número."); }
            catch (IllegalArgumentException | ArithmeticException ex) { salida.setText(ex.getMessage()); }
        });
    }

    static void abrir(String titulo, java.util.function.Supplier<Formulario> crear) {
        SwingUtilities.invokeLater(() -> {
            JFrame ventana = new JFrame(titulo);
            ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            ventana.setContentPane(crear.get());
            ventana.pack();
            ventana.setLocationByPlatform(true);
            ventana.setVisible(true);
        });
    }
}
