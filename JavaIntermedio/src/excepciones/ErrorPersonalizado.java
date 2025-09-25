package excepciones;

public class ErrorPersonalizado {
    public static void registrar(String nombre, int edad)
            throws EdadInvalidaException {
        if (edad < 18) {
            throw new EdadInvalidaException("Debe ser mayor de edad");
        }
        System.out.println("Usuario registrado: " + nombre);
    }

    public static void main(String[] args) {
        try {
            registrar("Lucía", 16);
        } catch (EdadInvalidaException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

// Excepción personalizada
class EdadInvalidaException extends Exception {
    public EdadInvalidaException(String mensaje) {
        super(mensaje);
    }
}
