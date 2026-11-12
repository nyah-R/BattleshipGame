package ort.da.obligatorio.modelo;

import java.util.ArrayList;

public class Oceano {

    private int cantCeldasH;
    private int cantCeldasV;
    private Flota flota;
    private Celda[][] matriz;

    private static final int MIN_CELDAS = 6;
    private static final int MAX_CELDAS = 12;
    private static final double MAX_DENSIDAD = 0.25;

    public Oceano(int cantCeldasH, int cantCeldasV, Flota flota) throws IngresoInvalidoException {
        this.cantCeldasH = cantCeldasH;
        this.cantCeldasV = cantCeldasV;
        this.flota = flota;
        validarCantCeldas();
        validarDensidad(); // Esto debe hacerse luego de crear la flota
        crearMatriz();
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

    public int cantCeldasOceano() {
        return cantCeldasH * cantCeldasV;
    }

    public int cantCeldasSanas() {
        return flota.cantCeldasSanas();
    }

    public int cantCeldasFlota() {
        return flota.cantCeldasFlota();
    }

    public boolean flotaHundida() {
        return flota.estaHundida();
    }

    // ---------Logica de validar creacion oceano + creacion -----------

    private void validarCantCeldas() throws IngresoInvalidoException {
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

    private void validarDensidad() throws IngresoInvalidoException {
        int celdasFlota = flota.cantCeldasFlota();
        int celdasOceano = cantCeldasOceano();
        if ((double) celdasFlota / celdasOceano >= MAX_DENSIDAD) {
            throw new IngresoInvalidoException("La flota ocupa " + celdasFlota + " de " + celdasOceano
                    + " celdas. Debe ocupar menos del 25% del océano.");
        }
    }

    private void crearMatriz() {
        this.matriz = new Celda[cantCeldasV][cantCeldasH];
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                matriz[i][j] = new Celda(i, j);
            }
        }
    }

    // --------Logica de posicionar Barco-------

    // valido limites
    private void validarCoordenadas(int fila, int columna) throws IngresoInvalidoException {
        if (fila < 0 || fila >= cantCeldasV || columna < 0 || columna >= cantCeldasH) {
            throw new IngresoInvalidoException("La posición del barco queda fuera del océano.");
        }
    }

    // obtengo la celda valida
    public Celda getCelda(int estaFila, int estaColumna) throws IngresoInvalidoException {
        validarCoordenadas(estaFila, estaColumna);
        return matriz[estaFila][estaColumna];
    }

    // obtengo la lista de celdas (dentro del tablero) donde va a ir posicionado en
    // barco
    private ArrayList<Celda> obtenerCeldas(int fila, int columna, Barco barco, Orientacion o)
            throws IngresoInvalidoException {
        ArrayList<Celda> celdas = new ArrayList<>();
        validarCoordenadas(fila, columna);
        for (int i = 0; i < barco.getTamanio(); i++) {
            int estaFila = fila;
            int estaColumna = columna;
            if (o == Orientacion.HORIZONTAL) {
                estaColumna += i;
            } else {
                estaFila += i;
            }
            validarCoordenadas(estaFila, estaColumna);
            celdas.add(getCelda(estaFila, estaColumna));
        }
        return celdas;
    }

    // Valida límites, celdas libres, adyacencia, y recién ahí ubica
    public void ubicarBarco(ArrayList<Celda> celdas) {

    }

}
