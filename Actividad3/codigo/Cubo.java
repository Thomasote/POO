public class Cubo extends FiguraGeometrica {
    private double lado;
    public Cubo(double lado) {
        this.lado=dimension(lado);
    }
    public double volumen() { return lado*lado*lado; }
    public double superficie() { return 6*lado*lado; }
}
