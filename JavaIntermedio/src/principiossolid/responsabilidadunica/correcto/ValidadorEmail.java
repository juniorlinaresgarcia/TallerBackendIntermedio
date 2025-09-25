package principiossolid.responsabilidadunica.correcto;

public class ValidadorEmail {
    public boolean esValido(String email) {
        return email.contains("@");
    }
}
