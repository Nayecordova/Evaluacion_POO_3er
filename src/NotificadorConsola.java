public class NotificadorConsola implements NotificadorRecepcion {
    @Override
    public void notificar(String mensaje) {
        System.out.println("Notificacion: " + mensaje);
    }

    @Override
    public void notificarError(Recepcion recepcion, String mensaje) {
        System.err.println("Error en recepción: " + mensaje);
    }
}
