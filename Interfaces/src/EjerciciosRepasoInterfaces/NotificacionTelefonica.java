package EjerciciosRepasoInterfaces;

public class NotificacionTelefonica implements Notificacion {
    public void enviar(String mensaje) {
        System.out.println("Enviando una notificacion telefonica... "+mensaje);
    }
}
