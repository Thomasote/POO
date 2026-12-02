import java.math.BigDecimal;

class Empleado {
    final String nombre, apellidos, cargo, genero;
    final int dias;
    final BigDecimal diario, otros, salud, pension;

    Empleado(String nombre, String apellidos, String cargo, String genero, int dias,
             BigDecimal diario, BigDecimal otros, BigDecimal salud, BigDecimal pension) {
        if (nombre.trim().isEmpty() || apellidos.trim().isEmpty())
            throw new IllegalArgumentException("Escribe nombre y apellidos.");
        if (dias < 1 || dias > 31) throw new IllegalArgumentException("Los días deben estar entre 1 y 31.");
        for (BigDecimal valor : new BigDecimal[]{diario,otros,salud,pension})
            if (valor.signum() < 0) throw new IllegalArgumentException("Los importes deben ser positivos o cero.");
        this.nombre=nombre.trim();
        this.apellidos=apellidos.trim();
        this.cargo=cargo;
        this.genero=genero;
        this.dias=dias;
        this.diario=diario;
        this.otros=otros;
        this.salud=salud;
        this.pension=pension;
    }

    BigDecimal sueldo() {
        return diario.multiply(BigDecimal.valueOf(dias)).add(otros).subtract(salud).subtract(pension);
    }
}
