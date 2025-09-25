package principiossolid.abiertocerrado.incorrecto;

public class CalculadoraDescuento {
    public double aplicarDescuento(String tipo, double precio) {
        if (tipo.equals("fijo")) {
            return precio - 10;
        } else if (tipo.equals("porcentaje")) {
            return precio * 0.9;
        } else {
            return precio;
        }
    }
}