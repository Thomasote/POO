public class Notas {
    private double[] notas;

    public Notas(double[] notas) {
        if (notas.length != 5) throw new IllegalArgumentException("Debe ingresar cinco notas.");
        this.notas = notas.clone();
        for (double nota : notas)
            if (!Double.isFinite(nota)) throw new IllegalArgumentException("Las notas deben ser números finitos.");
    }
    public double promedio() {
        double suma = 0;
        for (double nota : notas) suma += nota;
        return suma / notas.length;
    }
    public double desviacion() {
        double media = promedio(), suma = 0;
        for (double nota : notas) suma += Math.pow(nota - media, 2);
        return Math.sqrt(suma / notas.length);
    }
    public double mayor() {
        double mayor = notas[0];
        for (double nota : notas) if (nota > mayor) mayor = nota;
        return mayor;
    }
    public double menor() {
        double menor = notas[0];
        for (double nota : notas) if (nota < menor) menor = nota;
        return menor;
    }
}
