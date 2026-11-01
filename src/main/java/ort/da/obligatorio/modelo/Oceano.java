package ort.da.obligatorio.modelo;

public class Oceano {

    private int cantCeldasH;
    private int cantCeldasV;
    private Flota flota;
    private Celda[][] matriz;

    private static final int MIN_CELDAS = 6;
    private static final int MAX_CELDAS = 12;
    public Oceano(int cantCeldasH, int cantCeldasV){
        this.cantCeldasH = cantCeldasH;
        this.cantCeldasV = cantCeldasV;
        this.matriz = new Celda[cantCeldasV][cantCeldasH];
    }
    public int getCantCeldasH() {
        return cantCeldasH;
    }

    public int getCantCeldasV() {
        return cantCeldasV;
    }

    public Flota getFlota() {
        return flota;
    }

    public Celda[][] getMatriz() {
        return matriz;
    }

    public int cantCeldasOceano() {
        return cantCeldasH * cantCeldasV;
    }

    public void validarCantCeldas() throws IngresoInvalidoException {
        validarDimension(cantCeldasH);
        validarDimension(cantCeldasV);
    }

    private void validarDimension(int cant) throws IngresoInvalidoException {
        if (cant < MIN_CELDAS || cant > MAX_CELDAS) {
            throw new IngresoInvalidoException(
                    "La cantidad de celdas debe estar entre " + MIN_CELDAS + " y " + MAX_CELDAS
                            + " (ingresó " + cant + ")");
        }
    }

    public void validarDensidad() throws IngresoInvalidoException {
        int celdasFlota = flota.cantCeldasFlota();
        int celdasOceano = cantCeldasOceano();
        if ((double) celdasFlota / celdasOceano < 0.25) {
            throw new IngresoInvalidoException("La flota ocupa " + celdasFlota + " de " + celdasOceano
                    + " celdas. Debe ocupar menos del 25% del océano.");
        }
    }

}
