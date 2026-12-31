public class ValidadorRecepcionMp {

    public static final double PESO_MINIMO_PERMITIDO = 0.0;

    public void validar(RecepcionDetalle detalle) throws RecepcionMpException {
        if (detalle == null) {
            throw new DatosRecepcionInvalidosException("El detalle de recepción no puede ser nulo.");
        }

        var producto = detalle.getProducto();
        var balanza = detalle.getBalanza();

        if (producto == null) {
            throw new DatosRecepcionInvalidosException("El producto no puede ser nulo.");
        }
        if (balanza == null) {
            throw new DatosRecepcionInvalidosException("La balanza no puede ser nula.");
        }

        validarTextoObligatorio(producto.getEspecie(), "La especie del producto es obligatoria.");
        validarTextoObligatorio(producto.getNombre(), "El nombre del producto es obligatorio.");

        double peso = detalle.getPeso();
        if (Double.isNaN(peso) || Double.isInfinite(peso) || peso <= PESO_MINIMO_PERMITIDO) {
            throw new DatosRecepcionInvalidosException(
                "El peso debe ser mayor que " + PESO_MINIMO_PERMITIDO + "."
            );
        }

        if (peso < producto.getPesoMinimo() || peso > producto.getPesoMaximo()) {
            throw new PesoFueraDeRangoException(
                "Peso fuera de rango para " + producto.getNombre() + ": " + peso
            );
        }
    }

    private void validarTextoObligatorio(String valor, String mensaje) throws DatosRecepcionInvalidosException {
        if (valor == null || valor.isBlank()) {
            throw new DatosRecepcionInvalidosException(mensaje);
        }
    }
}
