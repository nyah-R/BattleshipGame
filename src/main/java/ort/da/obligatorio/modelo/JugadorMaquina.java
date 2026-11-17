package ort.da.obligatorio.modelo;

import java.util.List;
import java.util.Random;

public class JugadorMaquina extends Jugador {

    private Tactica tactica;

    private final Random aleatorio = new Random();

    public JugadorMaquina(int celdasH, int celdasV, List<Integer> cantidades, List<TipoBarco> tiposDisponibles,
            Tactica tactica) throws IngresoInvalidoException {
        super(celdasH, celdasV, cantidades, tiposDisponibles);
        this.tactica = tactica;
    }

    @Override
    protected Celda proximoDisparo(Oceano oceanoEnemigo) throws IngresoInvalidoException {
        return tactica.proximoDisparo(oceanoEnemigo);
    }

    // ---------- Ubicación de la flota ----------

    public void ubicarFlotaAleatoria() {
        while (!barcosPosicionados()) {
            probarUbicarSiguienteBarco();
        }
    }

    private void probarUbicarSiguienteBarco() {
        int fila = aleatorio.nextInt(oceano.getCantCeldasV());
        int columna = aleatorio.nextInt(oceano.getCantCeldasH());
        Orientacion orientacion = Orientacion.HORIZONTAL;
        if (aleatorio.nextBoolean()) {
            orientacion = Orientacion.VERTICAL;
        }
        try {
            ubicarBarco(fila, columna, orientacion);
        } catch (IngresoInvalidoException e) {
            // Posicion no válida => el océano no modificó nada, se reintenta
        }
    }
}
