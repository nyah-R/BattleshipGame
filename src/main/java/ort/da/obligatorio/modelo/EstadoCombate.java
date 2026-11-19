package ort.da.obligatorio.modelo;

public class EstadoCombate extends EstadoBatalla {

    public EstadoCombate(Batalla batalla) {
        super(batalla, "En combate");
    }

    @Override
    public Jugador getGanador() {
        return null; // sin ganador mientras la batalla no finalizó
    }

    @Override
    public void disparar(int fila, int col) throws IngresoInvalidoException {
        getBatalla().ejecutarDisparos(fila, col);
    }

    @Override
    public void librarBatalla() throws IngresoInvalidoException {
        throw new IngresoInvalidoException("Ya esta en combate");
    }
}
