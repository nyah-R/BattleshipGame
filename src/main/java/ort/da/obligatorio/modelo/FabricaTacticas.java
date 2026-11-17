package ort.da.obligatorio.modelo;

public class FabricaTacticas {

    // esto esta para desde Precarga no fallar en el nombre mal escrito
    public static final String SECUENCIAL = "Secuencial";
    public static final String ESPIRAL = "Espiral";
    public static final String CAZA_ATAQUE = "CazaAtaque";

    public static Tactica crearTactica(TipoTactica tt) throws IngresoInvalidoException {
        if (tt == null) {
            throw new IngresoInvalidoException("Debe seleccionar una táctica de juego");
        }
        if (tt.getNombre().equalsIgnoreCase(SECUENCIAL)) {
            return new Secuencial(tt);
        }
        if (tt.getNombre().equalsIgnoreCase(ESPIRAL)) {
            return new Espiral(tt);
        }
        if (tt.getNombre().equalsIgnoreCase(CAZA_ATAQUE)) {
            return new CazaAtaque(tt);
        }
        throw new IngresoInvalidoException("La táctica seleccionada no es válida");
    }
}
