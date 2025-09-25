package principiossolid.inversiondependencia.correcto;

class AutenticacionPorClave implements MetodoAutenticacion {
    public boolean validar(String usuario, String clave) {
        return clave.equals("1234");
    }
}

class AutenticacionPorToken implements MetodoAutenticacion {
    public boolean validar(String usuario, String token) {
        return token.equals("ABC123");
    }
}