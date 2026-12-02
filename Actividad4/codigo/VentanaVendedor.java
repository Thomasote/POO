public class VentanaVendedor extends Formulario {
    VentanaVendedor() {
        super("Registro del vendedor", "Nombre", "Apellidos", "Edad");
        boton("Registrar", () -> {
            Vendedor vendedor = new Vendedor(dato("Nombre"), dato("Apellidos"), Integer.parseInt(dato("Edad")));
            salida.setText(vendedor.imprimir());
        });
    }

    public static void main(String[] args) { abrir("Vendedor", VentanaVendedor::new); }
}
