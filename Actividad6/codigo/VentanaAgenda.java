import java.awt.*;
import java.io.IOException;
import java.nio.file.*;
import javax.swing.*;

public class VentanaAgenda extends JPanel {
    final Agenda agenda;
    final JTextField nombre=new JTextField(22), telefono=new JTextField(22);
    final JLabel estado=new JLabel("Escribe el nombre del contacto.");
    final JPanel botones=new JPanel(new GridLayout(1,4,6,6));

    VentanaAgenda(Path archivo) {
        super(new BorderLayout(8,12));
        agenda=new Agenda(archivo);
        setBorder(BorderFactory.createEmptyBorder(16,16,16,16));
        JPanel campos=new JPanel(new GridLayout(2,2,8,8));
        campos.add(new JLabel("Nombre del contacto"));
        campos.add(nombre);
        campos.add(new JLabel("Teléfono"));
        campos.add(telefono);
        add(campos,BorderLayout.NORTH);
        for (String accion : new String[]{"Create","Read","Update","Delete"}) {
            JButton boton=new JButton(accion);
            botones.add(boton);
            boton.addActionListener(e -> {
                if (accion.equals("Delete") && JOptionPane.showConfirmDialog(this,"¿Eliminar el contacto " + nombre.getText() + "?",
                    "Confirmar eliminación",JOptionPane.YES_NO_OPTION)!=JOptionPane.YES_OPTION) return;
                ejecutar(accion);
            });
        }
        add(botones,BorderLayout.CENTER);
        add(estado,BorderLayout.SOUTH);
    }

    void ejecutar(String accion) {
        try {
            String numero=agenda.operar(accion,nombre.getText(),telefono.getText());
            if (accion.equals("Read")) telefono.setText(numero);
            if (accion.equals("Delete")) telefono.setText("");
            String mensaje;
            switch (accion) {
                case "Create": mensaje="Contacto creado"; break;
                case "Read": mensaje="Contacto encontrado"; break;
                case "Update": mensaje="Teléfono actualizado"; break;
                default: mensaje="Contacto eliminado";
            }
            estado.setText(mensaje + ": " + nombre.getText().trim());
        } catch (IOException | IllegalArgumentException ex) { estado.setText(ex.getMessage()); }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame f=new JFrame("Agenda de contactos");
            f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            f.setContentPane(new VentanaAgenda(Paths.get("contactos.txt")));
            f.pack();
            f.setVisible(true);
        });
    }
}
