package principiossolid.abiertocerrado.correcto;

// Cliente
public class CalculadoraDescuento {
    public double calcular(Descuento descuento, double precio) {
        return descuento.aplicar(precio);
    }

    public static void main(String[] args) {
        CalculadoraDescuento calc = new CalculadoraDescuento();

        double precioFinal1 = calc.calcular(new DescuentoFijo(), 100);
        double precioFinal2 = calc.calcular(new DescuentoPorcentaje(), 100);

        System.out.println("Fijo: " + precioFinal1);       // 90.0
        System.out.println("Porcentaje: " + precioFinal2); // 90.0
    }
}