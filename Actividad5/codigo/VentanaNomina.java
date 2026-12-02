import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.math.BigDecimal;
import java.nio.file.*;
import java.text.NumberFormat;
import java.util.Locale;
import java.io.IOException;

public class VentanaNomina extends JPanel {
    final Nomina nomina = new Nomina();
    final DefaultTableModel filas = new DefaultTableModel(new String[]{"Nombre","Apellidos","Sueldo mensual"},0) {
        public boolean isCellEditable(int f, int c) { return false; }
    };
    final JLabel total = new JLabel();
    final NumberFormat pesos = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("es-CO"));
    final JMenuBar barra = new JMenuBar();

    VentanaNomina() {
        super(new BorderLayout(8,8));
        setBorder(BorderFactory.createEmptyBorder(14,14,14,14));
        JMenu menu = new JMenu("Nómina");
        barra.add(menu);
        for (String nombre : new String[]{"Agregar empleado","Calcular nómina","Guardar archivo"}) {
            JMenuItem item = new JMenuItem(nombre);
            menu.add(item);
            item.addActionListener(e -> {
                if (nombre.equals("Agregar empleado")) agregar();
                else if (nombre.equals("Calcular nómina")) {
                    actualizar();
                    JOptionPane.showMessageDialog(this, resumen(), "Nómina mensual", JOptionPane.PLAIN_MESSAGE);
                } else guardar();
            });
        }
        add(barra,BorderLayout.NORTH);
        add(new JScrollPane(new JTable(filas)),BorderLayout.CENTER);
        add(total,BorderLayout.SOUTH);
        setPreferredSize(new Dimension(560,260));
        actualizar();
    }

    private JPanel resumen() {
        JPanel panel=new JPanel(new BorderLayout(8,8));
        JScrollPane tabla=new JScrollPane(new JTable(filas));
        tabla.setPreferredSize(new Dimension(480,170));
        panel.add(tabla);
        panel.add(new JLabel(total.getText()),BorderLayout.SOUTH);
        return panel;
    }

    private void agregar() {
        String[] etiquetas={"Nombre","Apellidos","Cargo","Género","Salario por día","Días trabajados","Otros ingresos","Pagos por salud","Aporte a pensión"};
        JTextField nombre=new JTextField(), apellidos=new JTextField(), diario=new JTextField();
        JTextField otros=new JTextField("0"), salud=new JTextField("0"), pension=new JTextField("0");
        JComboBox<String> cargo=new JComboBox<>(new String[]{"Directivo","Estratégico","Operativo"});
        JComboBox<String> genero=new JComboBox<>(new String[]{"Masculino","Femenino"});
        JSpinner dias=new JSpinner(new SpinnerNumberModel(1,1,31,1));
        JComponent[] controles={nombre,apellidos,cargo,genero,diario,dias,otros,salud,pension};
        JPanel panel=new JPanel(new GridLayout(0,2,8,6));
        for (int i=0;i<etiquetas.length;i++) {
            panel.add(new JLabel(etiquetas[i]));
            panel.add(controles[i]);
        }
        while (JOptionPane.showConfirmDialog(this,panel,"Agregar empleado",JOptionPane.OK_CANCEL_OPTION)==JOptionPane.OK_OPTION) {
            try {
                dias.commitEdit();
                Empleado e=new Empleado(nombre.getText(),apellidos.getText(),cargo.getSelectedItem().toString(),
                    genero.getSelectedItem().toString(),(Integer)dias.getValue(),importe(diario),importe(otros),importe(salud),importe(pension));
                nomina.empleados.add(e);
                actualizar();
                return;
            } catch (NumberFormatException | java.text.ParseException ex) {
                JOptionPane.showMessageDialog(this,"Revisa los días y los importes. Escribe los valores sin separadores de miles.");
            } catch (IllegalArgumentException ex) { JOptionPane.showMessageDialog(this,ex.getMessage()); }
        }
    }

    private BigDecimal importe(JTextField campo) {
        return new BigDecimal(campo.getText().trim().replace(',','.'));
    }

    void actualizar() {
        filas.setRowCount(0);
        for (Empleado e : nomina.empleados) filas.addRow(new Object[]{e.nombre,e.apellidos,pesos.format(e.sueldo())});
        total.setText("Total de la nómina: " + pesos.format(nomina.total()));
    }

    private void guardar() {
        JFileChooser destino=new JFileChooser();
        destino.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        if (destino.showSaveDialog(this)!=JFileChooser.APPROVE_OPTION) return;
        Path carpeta=destino.getSelectedFile().toPath();
        if (Files.exists(carpeta.resolve("Nómina.txt")) && JOptionPane.showConfirmDialog(this,"¿Reemplazar Nómina.txt?","Guardar",JOptionPane.YES_NO_OPTION)!=JOptionPane.YES_OPTION) return;
        try { nomina.guardar(carpeta); JOptionPane.showMessageDialog(this,"Nómina.txt guardado."); }
        catch (IOException ex) { JOptionPane.showMessageDialog(this,"No se pudo guardar: " + ex.getMessage()); }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame f=new JFrame("Nómina de empleados");
            f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            f.setContentPane(new VentanaNomina());
            f.pack();
            f.setVisible(true);
        });
    }
}
