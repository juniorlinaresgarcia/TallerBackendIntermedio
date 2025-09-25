package excepciones;

public class UncheckedExceptionDemo {
    public static void main(String[] args) {
        try {
            registrarUsuario("Lucía", 16); // edad inválida
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        registrarUsuario("Carlos", 25); // edad válida
    }

    public static void registrarUsuario(String nombre, int edad) {
        if (edad < 18) {
            throw new IllegalArgumentException("La edad debe ser mayor o igual a 18");
        }
        System.out.println("Usuario registrado: " + nombre + ", edad: " + edad);
    }
}
