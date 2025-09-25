package principiossolid.inversiondependencia;

// Clase concreta para autenticación por contraseña
class AutenticacionPorClave {
    public boolean validar(String usuario, String clave) {
        return clave.equals("1234");
    }
}

// Clase concreta para autenticación por token
class AutenticacionPorToken {
    public boolean validar(String usuario, String token) {
        return token.equals("ABC123");
    }
}

// Cliente acoplado directamente a ambas implementaciones
class Autenticador {
    private AutenticacionPorClave authClave = new AutenticacionPorClave();
    private AutenticacionPorToken authToken = new AutenticacionPorToken();

    public boolean autenticarConClave(String usuario, String clave) {
        return authClave.validar(usuario, clave);
    }

    public boolean autenticarConToken(String usuario, String token) {
        return authToken.validar(usuario, token);
    }
}

public class DemoAutenticacionSinDIP {
    public static void main(String[] args) {
        Autenticador autenticador = new Autenticador();

        boolean accesoClave = autenticador.autenticarConClave("usuario1", "1234");
        boolean accesoToken = autenticador.autenticarConToken("usuario1", "ABC123");

        System.out.println("¿Acceso con clave? " + accesoClave);
        System.out.println("¿Acceso con token? " + accesoToken);
    }
}
