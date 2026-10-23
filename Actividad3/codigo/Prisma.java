public class Prisma extends FiguraGeometrica {
    private double largo, ancho, altura;
    public Prisma(double largo, double ancho, double altura) {
        this.largo=dimension(largo); this.ancho=dimension(ancho); this.altura=dimension(altura);
    }
    public double volumen() { return largo*ancho*altura; }
    public double superficie() { return 2*(largo*ancho+largo*altura+ancho*altura); }
}
