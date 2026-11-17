package ort.da.obligatorio.modelo;

import java.util.ArrayList;

public class Barco {

    private TipoBarco tipo;
    private ArrayList<Celda> celdas = new ArrayList<>();

    public Barco(TipoBarco tipo) {
        this.tipo = tipo;
    }

    public TipoBarco getTipo() {
        return tipo;
    }

    public String getNombre() {
        return tipo.getNombre();
    }

    public int getTamanio() {
        return tipo.getTamanio();
    }

    public boolean estaUbicado() {
        return !celdas.isEmpty();
    }

    public int cantCeldasIntactas() {
        return getTamanio() - cantCeldasImpactadas();
    }

    // celdas del barco
    private int cantCeldasImpactadas() {
        int impactadas = 0;
        for (Celda celda : celdas) {
            if (celda.isDisparada()) {
                impactadas++;
            }
        }
        return impactadas;
    }

    public boolean estaHundido() {
        return estaUbicado() && cantCeldasIntactas() == 0;
    }

    protected void agregarCelda(Celda celda) {
        celdas.add(celda);
    }
}
