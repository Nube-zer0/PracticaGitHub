package EjerciciosRepasoInterfaces;

public class UsoNotificacion {
    public static void main(String[] args) {
        NotificacionEmail notificacionEmail = new NotificacionEmail();
        NotificacionSMS notificacionSMS = new NotificacionSMS();
        NotificacionTelefonica notificacionTelefonica = new NotificacionTelefonica();
        notificacionEmail.enviar("Soy una notificación de un Email!");
        notificacionSMS.enviar("Soy una notificación de un SMS!");
        notificacionTelefonica.enviar("Soy una notificación telefónica!");
    }
}
