package principiossolid.inversiondependencia.correcto;

interface MetodoAutenticacion {
    boolean validar(String usuario, String credencial);
}