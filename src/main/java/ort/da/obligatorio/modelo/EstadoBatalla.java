package ort.da.obligatorio.modelo;

import java.util.List;

public abstract class EstadoBatalla {

    private Batalla batalla;
    private String nombre;

    public EstadoBatalla(Batalla batalla, String nombre) {
        this.batalla = batalla;
        this.nombre = nombre;
    }

    public Batalla getBatalla() {
        return batalla;
    }

    public String getNombre() {
        return nombre;
    }

    public abstract Jugador getGanador();

    public void ubicarBarco(int fila, int columna, Orientacion orientacion)
            throws IngresoInvalidoException {
        throw new IngresoInvalidoException("Solo se pueden ubicar barcos en preparación");
    }

    public boolean estaEnPreparacion() {
        return false;
    }

    public void disparar(int fila, int col) throws IngresoInvalidoException {
        throw new IngresoInvalidoException("La batalla no está en combate");
    }

    public void librarBatalla() throws IngresoInvalidoException {

    }

    public boolean revelaFlotaEnemiga() {
        return false;
    }
}
