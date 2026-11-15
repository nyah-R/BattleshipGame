package ort.da.obligatorio.modelo;

import java.util.List;

public abstract class Jugador {

    protected Oceano oceano;
    protected Flota flota;

    private static final double MAX_DENSIDAD = 0.25;

    public Jugador(int celdasH, int celdasV, List<Integer> cantidadesBarcos, List<TipoBarco> tipoBarcos)
            throws IngresoInvalidoException {
        this.oceano = new Oceano(celdasH, celdasV);
        this.flota = new Flota(cantidadesBarcos, tipoBarcos);
        validarDensidad();
    }

    private void validarDensidad() throws IngresoInvalidoException {
        double densidad = (double) flota.cantCeldasFlota() / oceano.cantCeldasOceano();
        if (densidad >= MAX_DENSIDAD) {
            throw new IngresoInvalidoException("El tamaño de la flota supera el 25% del océano.");
        }
    }

    public Oceano getOceano() {
        return oceano;
    }

    public boolean perdio() {
        return flota.estaHundida();
    }

    public int cantCeldasSanas() {
        return flota.cantCeldasSanas();
    }

    public int cantCeldasFlota() {
        return flota.cantCeldasFlota();
    }

    public boolean barcosPosicionados() {
        return flota.barcosPosicionados();
    }

    public int getCantCeldasH() {
        return oceano.getCantCeldasH();
    }

    public int getCantCeldasV() {
        return oceano.getCantCeldasV();
    }

    public void ubicarBarco(int fila, int columna, Orientacion orientacion)
            throws IngresoInvalidoException {
        Barco barco = flota.obtenerSiguienteBarcoAUbicar();
        oceano.ubicarBarco(fila, columna, barco, orientacion);
    }

    public List<Barco> getBarcosSinUbicar() {
        return flota.getBarcosSinUbicar();
    }

    public void recibirDisparo(int fila, int col) throws IngresoInvalidoException {
        Celda c = oceano.disparar(fila, col);
        if (c.tieneBarco()) {
            Barco b = c.getBarco();
            if (b.estaHundido()) {
                flota.agregarBarcoHundido(b);
            }
        }
    }

    public void dispararA(Jugador enemigo) throws IngresoInvalidoException {
        Celda celda = proximoDisparo(enemigo.getOceano());
        enemigo.recibirDisparo(celda.getFila(), celda.getColumna());
    }

    protected abstract Celda proximoDisparo(Oceano oceanoEnemigo) throws IngresoInvalidoException;
}
