package ort.da.obligatorio.modelo;

import java.util.List;

public class JugadorHumano extends Jugador {

    private int filaApuntada;
    private int columnaApuntada;

    public JugadorHumano(int celdasH, int celdasV, List<Integer> cantidades, List<TipoBarco> tiposDisponibles)
            throws IngresoInvalidoException {
        super(celdasH, celdasV, cantidades, tiposDisponibles);
    }

    public void apuntar(int fila, int columna) {
        this.filaApuntada = fila;
        this.columnaApuntada = columna;
    }

    @Override
    protected Celda proximoDisparo(Oceano oceanoEnemigo) throws IngresoInvalidoException {
        return oceanoEnemigo.getCelda(filaApuntada, columnaApuntada);
    }

}
