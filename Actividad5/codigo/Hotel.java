import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

class Huesped {
    final String nombre, apellidos, documento;
    Huesped(String nombre, String apellidos, String documento) {
        if (nombre.trim().isEmpty() || apellidos.trim().isEmpty() || !documento.trim().matches("[0-9]+"))
            throw new IllegalArgumentException("Escribe nombre, apellidos y un documento numérico.");
        this.nombre=nombre.trim();
        this.apellidos=apellidos.trim();
        this.documento=documento.trim();
    }
}

class Habitacion {
    final int numero, tarifa;
    Huesped huesped;
    LocalDate ingreso;

    Habitacion(int numero) {
        this.numero=numero;
        tarifa=numero <= 5 ? 120000 : 160000;
    }

    void ocupar(Huesped persona, LocalDate fecha) {
        if (huesped != null) throw new IllegalArgumentException("La habitación ya está ocupada.");
        huesped=persona;
        ingreso=fecha;
    }

    long dias(LocalDate salida) {
        if (huesped == null) throw new IllegalArgumentException("La habitación está disponible.");
        long dias=ChronoUnit.DAYS.between(ingreso,salida);
        if (dias <= 0) throw new IllegalArgumentException("La salida debe ser posterior al ingreso.");
        return dias;
    }

    long cobro(LocalDate salida) { return dias(salida)*tarifa; }

    void liberar(LocalDate salida) {
        dias(salida);
        huesped=null;
        ingreso=null;
    }
}

class Hotel {
    final Habitacion[] habitaciones=new Habitacion[10];
    Hotel() {
        for (int i=0;i<habitaciones.length;i++) habitaciones[i]=new Habitacion(i+1);
    }
    Habitacion buscar(int numero) {
        if (numero < 1 || numero > 10) throw new IllegalArgumentException("El número debe estar entre 1 y 10.");
        return habitaciones[numero-1];
    }
}
