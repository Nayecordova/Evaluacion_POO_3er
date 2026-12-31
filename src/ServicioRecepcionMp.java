import java.util.Objects;

public class ServicioRecepcionMp {

    private final ValidadorRecepcionMp validador;
    private final NotificadorRecepcion notificador;

    public ServicioRecepcionMp(ValidadorRecepcionMp validador, NotificadorRecepcion notificador) {
        this.validador = Objects.requireNonNull(validador, "validador no puede ser nulo");
        this.notificador = Objects.requireNonNull(notificador, "notificador no puede ser nulo");
    }

    public boolean registrarLote(Recepcion recepcion, RecepcionDetalle detalle) {
        if (recepcion == null) {
            notificador.notificarError(null, "La recepción no puede ser nula.");
            return false;
        }

        try {
            validador.validar(detalle);
            recepcion.agregarDetalle(detalle);
            return true;
        } catch (PesoFueraDeRangoException excepcionPeso) {
            notificador.notificarError(recepcion, "Peso fuera de rango: " + excepcionPeso.getMessage());
            return false;
        } catch (DatosRecepcionInvalidosException excepcionDatos) {
            notificador.notificarError(recepcion, "Datos de recepción inválidos: " + excepcionDatos.getMessage());
            return false;
        } catch (RecepcionMpException excepcionRecepcion) {
            notificador.notificarError(recepcion, "Error en recepción: " + excepcionRecepcion.getMessage());
            return false;
        }
    }
}
