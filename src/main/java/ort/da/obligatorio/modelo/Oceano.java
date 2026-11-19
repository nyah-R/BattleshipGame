package ort.da.obligatorio.modelo;

import java.util.ArrayList;
import java.util.List;

public class Oceano {

    private int cantCeldasH;
    private int cantCeldasV;
    private Celda[][] matriz;

    private static final int MIN_CELDAS = 6;
    private static final int MAX_CELDAS = 12;

    public Oceano(int cantCeldasH, int cantCeldasV) throws IngresoInvalidoException {
        this.cantCeldasH = cantCeldasH;
        this.cantCeldasV = cantCeldasV;
        validarCantCeldas();
        crearMatriz();
    }

    public int getCantCeldasH() {
        return cantCeldasH;
    }

    public int getCantCeldasV() {
        return cantCeldasV;
    }

    public int cantCeldasOceano() {
        return cantCeldasH * cantCeldasV;
    }

    public List<Celda> getCeldas(SituacionCelda situacion) {
        List<Celda> celdas = new ArrayList<>();
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (matriz[i][j].getSituacion() == situacion) {
                    celdas.add(matriz[i][j]);
                }
            }
        }
        return celdas;
    }

    public List<Celda> getCeldasVisiblesParaDuenio() {
        List<Celda> celdas = getCeldas(SituacionCelda.BARCO_SANO);
        celdas.addAll(getCeldas(SituacionCelda.IMPACTO));
        celdas.addAll(getCeldas(SituacionCelda.AGUA));
        return celdas;
    }

    public List<Celda> getCeldasVisiblesParaOponente() {
        List<Celda> celdas = getCeldas(SituacionCelda.IMPACTO);
        celdas.addAll(getCeldas(SituacionCelda.AGUA));
        return celdas;
    }

    public List<Celda> getCeldasSinDescubrir() {
        return getCeldas(SituacionCelda.BARCO_SANO);
    }
    
    // ---------Logica de validar creacion oceano + creacion -----------

    private void validarCantCeldas() throws IngresoInvalidoException {
        validarDimension(cantCeldasH, "horizontales");
        validarDimension(cantCeldasV, "verticales");
    }

    private void validarDimension(int cant, String lado) throws IngresoInvalidoException {
        if (cant < MIN_CELDAS || cant > MAX_CELDAS) {
            throw new IngresoInvalidoException(
                    "La cantidad de celdas " + lado + " debe estar entre " + MIN_CELDAS
                            + " y " + MAX_CELDAS + " (ingresó " + cant + ")");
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

    public boolean estaEnTablero(int fila, int columna) {
        return fila >= 0 && fila < cantCeldasV && columna >= 0 && columna < cantCeldasH;
    }

    private void validarCoordenadas(int fila, int columna) throws IngresoInvalidoException {
        if (!estaEnTablero(fila, columna)) {
            throw new IngresoInvalidoException("La posición del barco queda fuera del océano.");
        }
    }

    public Celda getCelda(int estaFila, int estaColumna) throws IngresoInvalidoException {
        validarCoordenadas(estaFila, estaColumna);
        return matriz[estaFila][estaColumna];
    }

    // celdas donde iria el barco
    private List<Celda> obtenerCeldas(int fila, int columna, Barco barco, Orientacion o)
            throws IngresoInvalidoException {
        List<Celda> celdas = new ArrayList<>();
        for (int i = 0; i < barco.getTamanio(); i++) {
            int estaFila = fila;
            int estaColumna = columna;
            if (o == Orientacion.HORIZONTAL) {
                estaColumna += i;
            } else {
                estaFila += i;
            }
            celdas.add(getCelda(estaFila, estaColumna));
        }
        return celdas;
    }

    // calcula, valida todo, y recien ahi modifica
    public void ubicarBarco(int fila, int columna, Barco barco, Orientacion orientacion)
            throws IngresoInvalidoException {
        List<Celda> celdas = obtenerCeldas(fila, columna, barco, orientacion);
        validarEspacioLibre(celdas);
        for (Celda celda : celdas) {
            celda.ponerBarco(barco);
            barco.agregarCelda(celda);
        }
    }

    private void validarEspacioLibre(List<Celda> celdas) throws IngresoInvalidoException {
        for (Celda celda : celdas) {
            if (hayBarcoAlrededor(celda)) {
                throw new IngresoInvalidoException("El barco se superpone o toca a otro barco.");
            }
        }
    }

    private boolean hayBarcoAlrededor(Celda celda) {
        for (int df = -1; df <= 1; df++) {
            for (int dc = -1; dc <= 1; dc++) {
                int f = celda.getFila() + df;
                int c = celda.getColumna() + dc;
                if (estaEnTablero(f, c) && matriz[f][c].tieneBarco()) {
                    return true;
                }
            }
        }
        return false;
    }

    // ---------------- Disparar ------------

    public Celda disparar(int fila, int col) throws IngresoInvalidoException {
        Celda c = getCelda(fila, col);
        c.disparar();
        return c;

    }

}
