import java.math.BigDecimal;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.io.IOException;
import java.util.ArrayList;

class Nomina {
    final ArrayList<Empleado> empleados = new ArrayList<>();

    BigDecimal total() {
        BigDecimal total=BigDecimal.ZERO;
        for (Empleado e : empleados) total=total.add(e.sueldo());
        return total;
    }

    void guardar(Path carpeta) throws IOException {
        StringBuilder texto = new StringBuilder("Nombre\tApellidos\tCargo\tGénero\tDías\tSalario diario\tOtros ingresos\tSalud\tPensión\tSueldo mensual\n");
        for (Empleado e : empleados) {
            texto.append(String.join("\t",e.nombre,e.apellidos,e.cargo,e.genero,Integer.toString(e.dias),
                e.diario.toPlainString(),e.otros.toPlainString(),e.salud.toPlainString(),e.pension.toPlainString(),e.sueldo().toPlainString())).append("\n");
        }
        texto.append("Total nómina\t").append(total().toPlainString()).append("\n");
        Files.write(carpeta.resolve("Nómina.txt"),texto.toString().getBytes(StandardCharsets.UTF_8));
    }
}
