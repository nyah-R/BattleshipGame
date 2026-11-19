package ort.da.obligatorio.modelo;

import java.util.Arrays;
import java.util.List;

public class Precarga {

    public static void cargar() throws IngresoInvalidoException {

        Fachada fachada = Fachada.getInstancia();

        cargarTiposBarco(fachada);
        cargarTiposTactica(fachada);
        cargarBatallasDemostracion(fachada);
    }

    private static void cargarTiposBarco(Fachada fachada) throws IngresoInvalidoException {
        fachada.agregarTipoBarco("Portaaviones", 5);
        fachada.agregarTipoBarco("Acorazado", 4);
        fachada.agregarTipoBarco("Crucero", 3);
        fachada.agregarTipoBarco("Submarino", 2);
        fachada.agregarTipoBarco("Destructor", 1);
    }

    private static void cargarTiposTactica(Fachada fachada) throws IngresoInvalidoException {
        fachada.agregarTipoTactica(FabricaTacticas.SECUENCIAL);
        fachada.agregarTipoTactica(FabricaTacticas.ESPIRAL);
        fachada.agregarTipoTactica(FabricaTacticas.CAZA_ATAQUE);
    }

    private static void cargarBatallasDemostracion(Fachada fachada) throws IngresoInvalidoException {

        TipoTactica secuencial = fachada.getTipoTacticas().get(0);
        TipoTactica espiral = fachada.getTipoTacticas().get(1);
        TipoTactica cazaAtaque = fachada.getTipoTacticas().get(2);

        fachada.crearBatalla("Bahía del Trueno", secuencial, 11, 10, Arrays.asList(1, 2, 0, 1, 0));

        // Perdida
        Batalla b0 = fachada.crearBatalla("", secuencial, 6, 6, Arrays.asList(0, 0, 0, 1, 1));
        b0.ubicarBarco(1, 3, Orientacion.HORIZONTAL);
        b0.ubicarBarco(5, 3, Orientacion.HORIZONTAL);
        b0.librarBatalla();
        List<Celda> listaC = b0.getJugadorMaquina().getOceano().getCeldas(SituacionCelda.LIBRE);
        Celda uno = b0.getJugadorMaquina().getOceano().getCeldas(SituacionCelda.BARCO_SANO)
                .get(0);
        b0.disparar(uno.getFila(), uno.getColumna());
        for (Celda c : listaC) {
            b0.disparar(c.getFila(), c.getColumna());
        }

        Batalla b1 = fachada.crearBatalla("Tormenta Roja", cazaAtaque, 6, 6, Arrays.asList(0, 0, 2, 0, 1));
        b1.ubicarBarco(1, 1, Orientacion.VERTICAL);

    
        Batalla b2 = fachada.crearBatalla("El Ocaso del Kraken", espiral, 8, 9, Arrays.asList(1, 2, 0, 0, 2));
        b2.ubicarBarco(2, 1, Orientacion.HORIZONTAL);
        b2.ubicarBarco(0, 7, Orientacion.VERTICAL);
        b2.ubicarBarco(4, 5, Orientacion.VERTICAL);
        b2.ubicarBarco(4, 1, Orientacion.HORIZONTAL);
        b2.ubicarBarco(0, 0, Orientacion.HORIZONTAL);
        b2.librarBatalla();
        b2.disparar(0, 0);

        // Ganada
        Batalla b3 = fachada.crearBatalla("Furia de Coral", secuencial, 6, 6, Arrays.asList(0, 0, 0, 1, 1));
        b3.ubicarBarco(5, 0, Orientacion.HORIZONTAL);
        b3.ubicarBarco(5, 3, Orientacion.HORIZONTAL);
        b3.librarBatalla();
        List<Celda> celdas = b3.getJugadorMaquina().getOceano().getCeldas(SituacionCelda.BARCO_SANO);
        for (Celda c : celdas) {
            b3.disparar(c.getFila(), c.getColumna());
        }
    }
}
