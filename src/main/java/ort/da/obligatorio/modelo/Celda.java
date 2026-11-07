package ort.da.obligatorio.modelo;

public class Celda {

    private int fila;
    private int columna;
    private Barco barco;
    private boolean disparada;

    public Celda(int fila, int columna) {
        this.fila = fila;
        this.columna = columna;
        this.barco = null;
        this.disparada = false;
    }

    public int getFila() {
        return fila;
    }

    public int getColumna() {
        return columna;
    }

    public boolean isDisparada() {
        return disparada;
    }

    protected void setBarco(Barco b) throws IngresoInvalidoException {
        if (barco != null) {
            throw new IngresoInvalidoException("La celda seleccionada ya posee un barco");
        }
        barco = b;
    }

}
