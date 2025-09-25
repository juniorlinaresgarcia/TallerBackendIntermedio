package principiossolid.responsabilidadunica;

public class EjemploIncorrecto {
    public void registrarUsuario(String nombre, String email) {
        // 1. Validar email
        if (!email.contains("@")) {
            throw new IllegalArgumentException("Email inválido");
        }

        // 2. Guardar en base de datos
        System.out.println("Guardando usuario en BD...");

        // 3. Enviar correo de bienvenida
        System.out.println("Enviando correo a " + email);
    }
}
