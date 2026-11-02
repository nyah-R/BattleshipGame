package ort.da.obligatorio.modelo;

public class Celda {

    private int fila;
    private int columna;
    private boolean disparada;

    public Celda(int fila, int columna) {
        this.fila = fila;
        this.columna = columna;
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

}
