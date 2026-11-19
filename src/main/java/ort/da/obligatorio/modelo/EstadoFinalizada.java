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

    @Override
    public String getNombre() {
        if (getBatalla().esGanada()) {
            return "Ganada";
        }
        return "Perdida";
    }

    @Override
    public void librarBatalla() throws IngresoInvalidoException {
        throw new IngresoInvalidoException("Ya esta Finalizada");
    }

    @Override
    public boolean revelaFlotaEnemiga() {
        return getBatalla().esPerdida();
    }

    @Override
    public void disparar(int fila, int col) throws IngresoInvalidoException {
        throw new IngresoInvalidoException("La batalla ya finalizó");
    }
}
