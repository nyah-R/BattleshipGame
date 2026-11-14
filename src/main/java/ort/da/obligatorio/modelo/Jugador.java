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

    public boolean perdio() {
        return flota.estaHundida();
    }

    public int cantCeldasSanas() {
        return flota.cantCeldasSanas();
    }

    public int cantCeldasFlota() {
        return flota.cantCeldasFlota();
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
}
