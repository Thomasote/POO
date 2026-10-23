public class Cilindro extends FiguraGeometrica {
    private double radio, altura;
    public Cilindro(double radio, double altura) {
        this.radio=dimension(radio); this.altura=dimension(altura);
    }
    public double volumen() { return Math.PI*radio*radio*altura; }
    public double superficie() { return 2*Math.PI*radio*(radio+altura); }
}
