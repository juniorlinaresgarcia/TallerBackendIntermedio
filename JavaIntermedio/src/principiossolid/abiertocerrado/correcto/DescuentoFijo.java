package principiossolid.abiertocerrado.correcto;

// Implementaciones
class DescuentoFijo implements Descuento {
    public double aplicar(double precio) {
        return precio - 10;
    }
}
