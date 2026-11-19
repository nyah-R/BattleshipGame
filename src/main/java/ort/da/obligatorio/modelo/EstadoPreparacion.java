package ort.da.obligatorio.modelo;

public class EstadoPreparacion extends EstadoBatalla {

    public EstadoPreparacion(Batalla batalla) {
        super(batalla, "En preparación");
    }

    @Override
    public Jugador getGanador() {
        return null; // sin ganador mientras la batalla no finalizó
    }

    @Override
    public void ubicarBarco(int fila, int columna, Orientacion orientacion)
            throws IngresoInvalidoException {
        getBatalla().ubicarBarcoHumano(fila, columna, orientacion);
    }

    @Override
    public boolean estaEnPreparacion() {
        return true;
    }

    @Override
    public void librarBatalla() throws IngresoInvalidoException {
        getBatalla().iniciarCombate();
    }

    @Override
    public void disparar(int fila, int col) throws IngresoInvalidoException {
        throw new IngresoInvalidoException("La batalla no está en combate");
    }

}
