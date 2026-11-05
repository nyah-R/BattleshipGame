package ort.da.obligatorio.modelo;

public class EstadoFinalizada extends EstadoBatalla {

    public EstadoFinalizada(Batalla batalla) {
        super(batalla, "Finalizada");
    }

    @Override
    public Jugador getGanador() {
        Jugador ganador = getBatalla().getJugadorHumano();
        if (ganador.perdio()) {
            ganador = getBatalla().getJugadorMaquina();
        }
        return ganador;
    }

}
