package principiossolid.responsabilidadunica.correcto;

public class EjemploCorrecto {
    private ValidadorEmail validador = new ValidadorEmail();
    private UsuarioRepository repo = new UsuarioRepository();
    private EmailService emailService = new EmailService();

    public void registrarUsuario(String nombre, String email) {
        if (!validador.esValido(email)) {
            throw new IllegalArgumentException("Email inválido");
        }

        repo.guardar(nombre, email);
        emailService.enviarBienvenida(email);
    }
}
