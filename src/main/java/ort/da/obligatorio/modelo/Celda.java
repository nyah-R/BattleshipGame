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

    public Barco getBarco() {
        return barco;
    }

    public boolean isDisparada() {
        return disparada;
    }

    public boolean tieneBarco() {
        return barco != null;
    }

    public boolean esImpacto() {
        return isDisparada() && tieneBarco();
    }

    public boolean esAgua() {
        return isDisparada() && !tieneBarco();
    }

    public boolean esBarcoSano() {
        return !isDisparada() && tieneBarco();
    }

    public SituacionCelda getSituacion() {
        if (esImpacto())
            return SituacionCelda.IMPACTO;
        if (esAgua())
            return SituacionCelda.AGUA;
        if (tieneBarco())
            return SituacionCelda.BARCO_SANO;
        return SituacionCelda.LIBRE;
    }

    public void recibirDisparo() throws IngresoInvalidoException {
        if (isDisparada()) {
            throw new IngresoInvalidoException("La celda ya fue disparada");
        }
        disparada = true;
    }

    protected void ponerBarco(Barco b) throws IngresoInvalidoException {
        if (b == null) {
            throw new IngresoInvalidoException("Debe indicar un barco");
        }
        if (barco != null) {
            throw new IngresoInvalidoException("La celda seleccionada ya posee un barco");
        }
        barco = b;
    }

}
