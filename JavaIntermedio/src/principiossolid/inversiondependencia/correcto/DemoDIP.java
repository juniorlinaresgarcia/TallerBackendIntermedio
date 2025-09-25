package principiossolid.inversiondependencia.correcto;

public class DemoDIP {
    public static void main(String[] args) {
        // Puedes cambiar la implementación sin tocar Autenticador
        MetodoAutenticacion metodo = new AutenticacionPorToken(); // o new AutenticacionPorClave()
        Autenticador autenticador = new Autenticador(metodo);

        boolean acceso = autenticador.autenticar("usuario1", "ABC123");
        System.out.println("¿Acceso permitido? " + acceso);
    }
}