public abstract class FiguraGeometrica {
    public abstract double volumen();
    public abstract double superficie();

    protected static double dimension(double valor) {
        if (!Double.isFinite(valor) || valor <= 0)
            throw new IllegalArgumentException("Las medidas deben ser positivas y finitas.");
        return valor;
    }
}
