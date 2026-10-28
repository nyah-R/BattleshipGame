package ort.da.obligatorio.modelo;

import java.util.ArrayList;

public class Barco {

    private TipoBarco tipo;
    private ArrayList<Celda> celdas = new ArrayList<>();

    public String getNombre() {
        return tipo.getNombre();
    }

    public TipoBarco getTipo() {
        return tipo;
    }

    public ArrayList<Celda> getCeldas() {
        return celdas;
    }

    public int getTamanio() {
        return tipo.getTamanio();
    }

    public boolean estaUbicado() {
        return tipo.getTamanio() == celdas.size();
    }

    public int cantCeldasIntactas() {
        int cant = 0;
        for (Celda celda : celdas) {
            if (!celda.isDisparada()) {
                cant++;
            }
        }
        return cant;
    }

    public boolean estaHundido() {
        return estaUbicado() && cantCeldasIntactas() == 0;
    }

}
