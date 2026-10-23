public class Piramide extends FiguraGeometrica {
    private double base, altura, apotema;
    public Piramide(double base, double altura, double apotema) {
        this.base=dimension(base); this.altura=dimension(altura); this.apotema=dimension(apotema);
    }
    public double volumen() { return base*base*altura/3.0; }
    public double superficie() { return base*base+2*base*apotema; }
}
