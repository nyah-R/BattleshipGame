package ort.da.obligatorio.modelo;

public class EstadoPreparacion extends EstadoBatalla {

    // no paso el nombre por el constructor porque todos los EstadosPreparacion
    // tienen el mismo nombre,
    // => lo seteo fijo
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

}
