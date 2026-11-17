package ort.da.obligatorio.modelo;

import java.util.Arrays;

public class Precarga {

    public static void cargar() throws IngresoInvalidoException {

        Fachada fachada = Fachada.getInstancia();

        fachada.agregarTipoBarco("Portaaviones", 5);
        fachada.agregarTipoBarco("Acorazado", 4);
        fachada.agregarTipoBarco("Crucero", 3);
        fachada.agregarTipoBarco("Submarino", 2);
        fachada.agregarTipoBarco("Destructor", 1);

        fachada.agregarTipoTactica(FabricaTacticas.SECUENCIAL);
        fachada.agregarTipoTactica(FabricaTacticas.ESPIRAL);
        fachada.agregarTipoTactica(FabricaTacticas.CAZA_ATAQUE);

        TipoTactica secuencial = fachada.getTipoTacticas().get(0);
        fachada.crearBatalla("Bahía del Trueno", secuencial, 11, 10, Arrays.asList(1, 2, 0, 1, 0));
        fachada.crearBatalla("Tormenta Roja", secuencial, 6, 6, Arrays.asList(0, 0, 2, 0, 1));
    }
}
