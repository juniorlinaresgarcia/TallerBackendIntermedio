package principiossolid.liskov.correcto;

import java.util.Arrays;
import java.util.List;

interface Notificador {
    void enviar(String mensaje);
}

class NotificadorEmail implements Notificador {
    public void enviar(String mensaje) {
        System.out.println("Email enviado: " + mensaje);
    }
}

class NotificadorSMS implements Notificador {
    public void enviar(String mensaje) {
        String corto = mensaje.length() > 160 ? mensaje.substring(0, 160) : mensaje;
        System.out.println("SMS enviado: " + corto);
    }
}

public class DemoLSPCorrecto {
    public static void main(String[] args) {
        List<Notificador> canales = Arrays.asList(
                new NotificadorEmail(),
                new NotificadorSMS()
        );

        for (Notificador canal : canales) {
            canal.enviar("Este mensaje es demasiado largo para SMS, pero el sistema lo adapta sin fallar.");
        }
    }
}