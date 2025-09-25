package principiossolid.liskov;

class Notificador {
    void enviar(String mensaje) {
        System.out.println("Enviando notificación: " + mensaje);
    }
}

class NotificadorSMS extends Notificador {
    @Override
    void enviar(String mensaje) {
        if (mensaje.length() > 160) {
            throw new UnsupportedOperationException("El mensaje SMS excede los 160 caracteres");
        }
        System.out.println("SMS enviado: " + mensaje);
    }
}

public class DemoLSPIncorrecto {
    public static void main(String[] args) {
       Notificador n1 = new Notificador();
       Notificador n2 = new NotificadorSMS(); // Sustitución peligrosa

        n1.enviar("Bienvenido al sistema"); // ✅ OK

        // 💥 Violación de LSP: se espera que NotificadorSMS se comporte como Notificador
        n2.enviar("Este mensaje es demasiado largo para ser enviado por SMS, pero el sistema no lo sabe y falla en tiempo de ejecución.");
    }
}
