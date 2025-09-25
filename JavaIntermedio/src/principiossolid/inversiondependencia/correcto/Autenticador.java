package principiossolid.inversiondependencia.correcto;

class Autenticador {
    private MetodoAutenticacion metodo;

    // ✅ Se inyecta la abstracción, no una clase concreta
    public Autenticador(MetodoAutenticacion metodo) {
        this.metodo = metodo;
    }

    public boolean autenticar(String usuario, String credencial) {
        return metodo.validar(usuario, credencial);
    }
}