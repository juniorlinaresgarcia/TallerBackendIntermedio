package principiossolid.abiertocerrado.correcto;

class DescuentoPorcentaje implements Descuento {
    public double aplicar(double precio) {
        return precio * 0.9;
    }
}
