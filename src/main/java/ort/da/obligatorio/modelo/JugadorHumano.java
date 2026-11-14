package ort.da.obligatorio.modelo;

import java.util.List;

public class JugadorHumano extends Jugador {

    public JugadorHumano(int celdasH, int celdasV, List<Integer> cantidades, List<TipoBarco> tiposDisponibles)
            throws IngresoInvalidoException {
        super(celdasH, celdasV, cantidades, tiposDisponibles);
    }

}
