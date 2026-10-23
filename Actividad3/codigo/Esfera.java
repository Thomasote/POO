public class Esfera extends FiguraGeometrica {
    private double radio;
    public Esfera(double radio) {
        this.radio=dimension(radio);
    }
    public double volumen() { return 4.0/3.0*Math.PI*radio*radio*radio; }
    public double superficie() { return 4*Math.PI*radio*radio; }
}
