import java.io.*;
import java.nio.charset.StandardCharsets;
import javax.swing.JFileChooser;

public class LeerArchivo extends Formulario {
    LeerArchivo() {
        super("Lectura de archivos de texto UTF-8", "Archivo");
        entradas.get("Archivo").setText("prueba.txt");
        boton("Examinar", () -> {
            JFileChooser selector = new JFileChooser();
            if (selector.showOpenDialog(this) == JFileChooser.APPROVE_OPTION)
                entradas.get("Archivo").setText(selector.getSelectedFile().getPath());
        });
        boton("Leer", () -> {
            try { salida.setText(leer(dato("Archivo"))); salida.setCaretPosition(0); }
            catch (IOException ex) { salida.setText("No se pudo leer el archivo: " + ex.getMessage()); }
        });
    }

    static String leer(String ruta) throws IOException {
        try (BufferedReader lector = new BufferedReader(new InputStreamReader(new FileInputStream(ruta), StandardCharsets.UTF_8))) {
            StringBuilder texto = new StringBuilder();
            char[] buffer=new char[4096];
            int n;
            while ((n=lector.read(buffer)) != -1) texto.append(buffer,0,n);
            return texto.toString();
        }
    }

    public static void main(String[] args) { abrir("Leer archivo", LeerArchivo::new); }
}
