import javax.swing.*;
import java.awt.*;
import java.util.Locale;

public class VentanaFiguras extends JFrame {
    private JComboBox<String> selector = new JComboBox<>(new String[]{"Cilindro","Esfera","Pirámide","Cubo","Prisma rectangular"});
    private JTextField[] campos = new JTextField[3];
    private JLabel[] etiquetas = new JLabel[3];
    private JLabel resultado = new JLabel("Seleccione una figura e ingrese sus medidas.");
    private DibujoFigura dibujo = new DibujoFigura();
    private FiguraGeometrica figura;
    private String[][] nombres = {{"Radio","Altura"},{"Radio"},{"Lado de la base","Altura","Apotema lateral"},{"Lado"},{"Largo","Ancho","Altura"}};

    public VentanaFiguras() {
        super("Ejercicio 8.3 - Figuras geométricas");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JPanel datos=new JPanel(new GridLayout(0,2,8,12));
        datos.setBorder(BorderFactory.createEmptyBorder(16,16,16,16));
        datos.add(new JLabel("Figura:")); datos.add(selector);
        for(int i=0;i<3;i++) {
            etiquetas[i]=new JLabel(); campos[i]=new JTextField(10);
            datos.add(etiquetas[i]); datos.add(campos[i]);
        }
        JButton calcular=new JButton("Calcular"), limpiar=new JButton("Limpiar");
        datos.add(calcular); datos.add(limpiar);
        selector.addActionListener(e -> cambiarFigura());
        calcular.addActionListener(e -> calcular());
        limpiar.addActionListener(e -> cambiarFigura());
        resultado.setBorder(BorderFactory.createEmptyBorder(12,16,16,16));
        add(datos,BorderLayout.CENTER); add(dibujo,BorderLayout.EAST); add(resultado,BorderLayout.SOUTH);
        cambiarFigura(); setSize(660,340); setLocationRelativeTo(null);
    }
    private void cambiarFigura() {
        int tipo=selector.getSelectedIndex();
        figura=null;
        for(int i=0;i<3;i++) {
            boolean visible=i<nombres[tipo].length;
            etiquetas[i].setVisible(visible); campos[i].setVisible(visible); campos[i].setText("");
            if(visible) etiquetas[i].setText(nombres[tipo][i]+" (cm):");
        }
        dibujo.setTipo(tipo); resultado.setText("Ingrese las medidas en centímetros.");
    }
    static double leerMedida(String texto) {
        if(texto.trim().isEmpty()) throw new IllegalArgumentException("Complete todas las medidas.");
        try { return FiguraGeometrica.dimension(Double.parseDouble(texto.trim().replace(',','.'))); }
        catch(NumberFormatException e) { throw new IllegalArgumentException("Las medidas deben ser numéricas."); }
    }
    private void calcular() {
        try {
            int tipo=selector.getSelectedIndex(); double[] v=new double[3];
            for(int i=0;i<nombres[tipo].length;i++) v[i]=leerMedida(campos[i].getText());
            switch(tipo) {
                case 0: figura=new Cilindro(v[0],v[1]); break;
                case 1: figura=new Esfera(v[0]); break;
                case 2: figura=new Piramide(v[0],v[1],v[2]); break;
                case 3: figura=new Cubo(v[0]); break;
                default: figura=new Prisma(v[0],v[1],v[2]);
            }
            double volumen=figura.volumen(), superficie=figura.superficie();
            if(!Double.isFinite(volumen) || !Double.isFinite(superficie))
                throw new IllegalArgumentException("Las medidas son demasiado grandes.");
            resultado.setText(String.format(Locale.US,"<html>Volumen: %.2f cm³<br>Superficie: %.2f cm²</html>",volumen,superficie));
        } catch(IllegalArgumentException e) {
            figura=null; resultado.setText("Revise las medidas ingresadas.");
            JOptionPane.showMessageDialog(this,e.getMessage(),"Revisar datos",JOptionPane.WARNING_MESSAGE);
        }
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VentanaFiguras().setVisible(true));
    }
}
