public interface NotificadorRecepcion {
    void notificar(String mensaje);
    void notificarError(Recepcion recepcion, String mensaje);
}
