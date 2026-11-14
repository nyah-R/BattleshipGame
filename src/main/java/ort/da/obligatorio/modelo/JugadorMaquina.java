package ort.da.obligatorio.modelo;

import java.util.List;

public class JugadorMaquina extends Jugador {

    private Tactica tactica;

    public JugadorMaquina(int celdasH, int celdasV, List<Integer> cantidades, List<TipoBarco> tiposDisponibles,
            Tactica tactica) throws IngresoInvalidoException {
        super(celdasH, celdasV, cantidades, tiposDisponibles);
        this.tactica = tactica;
    }
}
