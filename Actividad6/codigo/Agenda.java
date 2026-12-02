import java.io.IOException;
import java.nio.channels.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

class Agenda {
    private final Path archivo;

    Agenda(Path archivo) { this.archivo=archivo.toAbsolutePath(); }

    private Map<String,String> leer() throws IOException {
        Map<String,String> registros=new LinkedHashMap<>();
        if (Files.notExists(archivo)) return registros;
        for (String linea : Files.readAllLines(archivo,StandardCharsets.UTF_8)) {
            String[] partes=linea.split("\t",-1);
            if (partes.length!=2 || registros.put(partes[0],partes[1])!=null)
                throw new IOException("El archivo contiene un registro inválido.");
        }
        return registros;
    }

    String operar(String accion,String nombre,String telefono) throws IOException {
        nombre=nombre.trim();
        telefono=telefono.trim();
        if (nombre.isEmpty() || nombre.matches("(?s).*[\\t\\n\\r].*"))
            throw new IllegalArgumentException("Escribe un nombre válido.");
        if ((accion.equals("Create") || accion.equals("Update")) && !telefono.matches("[+]?[0-9]{3,15}"))
            throw new IllegalArgumentException("Escribe de 3 a 15 dígitos, con + opcional al inicio.");
        Path bloqueo=archivo.resolveSibling(archivo.getFileName()+".lock");
        try (FileChannel canal=FileChannel.open(bloqueo,StandardOpenOption.CREATE,StandardOpenOption.WRITE);
             FileLock turno=canal.lock()) {
            Map<String,String> datos=leer();
            if (!accion.equals("Create") && !datos.containsKey(nombre))
                throw new IllegalArgumentException("El contacto no existe.");
            switch (accion) {
                case "Read": return datos.get(nombre);
                case "Create":
                    if (datos.containsKey(nombre)) throw new IllegalArgumentException("Ese nombre ya existe.");
                    datos.put(nombre,telefono);
                    break;
                case "Update": datos.put(nombre,telefono); break;
                case "Delete": datos.remove(nombre); break;
                default: throw new IllegalArgumentException("Operación desconocida.");
            }
            Path temporal=Files.createTempFile(archivo.getParent(),"agenda-", ".tmp");
            try {
                List<String> lineas=new ArrayList<>();
                for (Map.Entry<String,String> fila : datos.entrySet()) lineas.add(fila.getKey()+"\t"+fila.getValue());
                Files.write(temporal,lineas,StandardCharsets.UTF_8);
                try { Files.move(temporal,archivo,StandardCopyOption.ATOMIC_MOVE,StandardCopyOption.REPLACE_EXISTING); }
                catch (AtomicMoveNotSupportedException ex) { Files.move(temporal,archivo,StandardCopyOption.REPLACE_EXISTING); }
            } finally { Files.deleteIfExists(temporal); }
            return telefono;
        }
    }
}
