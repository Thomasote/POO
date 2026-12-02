import javax.swing.*;
import javax.swing.event.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class VentanaHotel extends JPanel {
    final Hotel hotel=new Hotel();
    final DefaultTableModel filas=new DefaultTableModel(new String[]{"Habitación","Tarifa por día ($)","Estado"},0) {
        public boolean isCellEditable(int f,int c) { return false; }
    };
    final JTable tabla=new JTable(filas);
    final JLabel mensaje=new JLabel("Selecciona una habitación para registrar el ingreso.");

    VentanaHotel() {
        super(new BorderLayout(8,8));
        setPreferredSize(new Dimension(570,330));
        setBorder(BorderFactory.createEmptyBorder(12,12,12,12));
        JMenuBar barra=new JMenuBar();
        JMenu menu=new JMenu("Recepción");
        JMenuItem consultar=new JMenuItem("Consultar habitaciones"), salir=new JMenuItem("Salida de huéspedes");
        menu.add(consultar);
        menu.add(salir);
        barra.add(menu);
        consultar.addActionListener(e -> consultar());
        salir.addActionListener(e -> salida());
        add(barra,BorderLayout.NORTH);
        add(new JScrollPane(tabla),BorderLayout.CENTER);
        JPanel pie=new JPanel(new BorderLayout());
        JButton ingreso=new JButton("Registrar ingreso");
        ingreso.addActionListener(e -> ingreso(tabla.getSelectedRow()));
        pie.add(mensaje);
        pie.add(ingreso,BorderLayout.EAST);
        add(pie,BorderLayout.SOUTH);
        actualizar();
    }

    void actualizar() {
        filas.setRowCount(0);
        for (Habitacion h : hotel.habitaciones)
            filas.addRow(new Object[]{h.numero,h.tarifa,h.huesped==null ? "Disponible" : "No disponible"});
    }

    private void consultar() {
        JTable lista=new JTable(filas);
        JScrollPane scroll=new JScrollPane(lista);
        scroll.setPreferredSize(new Dimension(440,200));
        if (JOptionPane.showConfirmDialog(this,scroll,"Selecciona una habitación",JOptionPane.OK_CANCEL_OPTION)==JOptionPane.OK_OPTION)
            ingreso(lista.getSelectedRow());
    }

    private void ingreso(int fila) {
        if (fila<0) { aviso("Selecciona una habitación."); return; }
        Habitacion h=hotel.buscar(fila+1);
        if (h.huesped!=null) { aviso("La habitación ya está ocupada."); return; }
        JPanel datos=new JPanel(new GridLayout(0,2,6,6));
        String[] titulos={"Nombre","Apellidos","Documento","Ingreso (AAAA-MM-DD)"};
        JTextField[] entrada=new JTextField[4];
        for (int i=0;i<4;i++) {
            datos.add(new JLabel(titulos[i]));
            entrada[i]=new JTextField(14);
            datos.add(entrada[i]);
        }
        while (JOptionPane.showConfirmDialog(this,datos,"Ingreso · habitación " + h.numero,JOptionPane.OK_CANCEL_OPTION)==JOptionPane.OK_OPTION) {
            try {
                Huesped p=new Huesped(entrada[0].getText(),entrada[1].getText(),entrada[2].getText());
                h.ocupar(p,LocalDate.parse(entrada[3].getText().trim()));
                actualizar();
                mensaje.setText("Ingreso registrado en habitación " + h.numero);
                return;
            } catch (DateTimeParseException ex) { aviso("Usa una fecha válida en formato AAAA-MM-DD."); }
              catch (IllegalArgumentException ex) { aviso(ex.getMessage()); }
        }
    }

    private void salida() {
        String dato=JOptionPane.showInputDialog(this,"Número de habitación a entregar");
        if (dato==null) return;
        try {
            Habitacion h=hotel.buscar(Integer.parseInt(dato.trim()));
            if (h.huesped==null) { aviso("La habitación está disponible."); return; }
            liquidar(h);
        } catch (NumberFormatException ex) { aviso("Ingresa un número entero."); }
          catch (IllegalArgumentException ex) { aviso(ex.getMessage()); }
    }

    private void liquidar(Habitacion h) {
        JDialog dialogo=new JDialog(SwingUtilities.getWindowAncestor(this),"Salida · habitación " + h.numero,Dialog.ModalityType.APPLICATION_MODAL);
        JPanel panel=new JPanel(new GridLayout(0,1,6,6));
        panel.setBorder(BorderFactory.createEmptyBorder(12,12,12,12));
        panel.add(new JLabel(h.huesped.nombre + " " + h.huesped.apellidos + " · Ingreso " + h.ingreso));
        panel.add(new JLabel("Fecha de salida (AAAA-MM-DD)"));
        JTextField fecha=new JTextField();
        panel.add(fecha);
        JLabel resultado=new JLabel("Ingresa una fecha posterior al ingreso.");
        JButton calcular=new JButton("Calcular total"), registrar=new JButton("Registrar salida");
        calcular.setEnabled(false);
        registrar.setEnabled(false);
        fecha.getDocument().addDocumentListener(new DocumentListener() {
            void validar() {
                registrar.setEnabled(false);
                try {
                    h.dias(LocalDate.parse(fecha.getText().trim()));
                    calcular.setEnabled(true);
                    resultado.setText("Fecha válida.");
                } catch (RuntimeException ex) {
                    calcular.setEnabled(false);
                    resultado.setText("Ingresa una fecha válida posterior al ingreso.");
                }
            }
            public void insertUpdate(DocumentEvent e) { validar(); }
            public void removeUpdate(DocumentEvent e) { validar(); }
            public void changedUpdate(DocumentEvent e) { validar(); }
        });
        calcular.addActionListener(e -> {
            LocalDate fin=LocalDate.parse(fecha.getText().trim());
            resultado.setText(h.dias(fin) + " día(s) · Total: $" + h.cobro(fin));
            registrar.setEnabled(true);
        });
        registrar.addActionListener(e -> {
            h.liberar(LocalDate.parse(fecha.getText().trim()));
            actualizar();
            mensaje.setText("Salida registrada en habitación " + h.numero);
            dialogo.dispose();
        });
        panel.add(calcular);
        panel.add(resultado);
        panel.add(registrar);
        dialogo.setContentPane(panel);
        dialogo.pack();
        dialogo.setLocationRelativeTo(this);
        dialogo.setVisible(true);
    }

    private void aviso(String texto) { JOptionPane.showMessageDialog(this,texto); }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame f=new JFrame("Hotel · Recepción");
            f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            f.setContentPane(new VentanaHotel());
            f.pack();
            f.setVisible(true);
        });
    }
}
