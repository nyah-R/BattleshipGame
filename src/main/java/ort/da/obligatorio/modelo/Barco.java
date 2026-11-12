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
        return getTamanio() == celdas.size();
    }

    public boolean estaHundido() {
        return estaUbicado() && cantCeldasIntactas() == 0;
    }

    public int cantCeldasIntactas() {
        int cant = 0;
        for (Celda celda : celdas) {
            if (!celda.fueDisparada()) {
                cant++;
            }
        }
        return cant;
    }

    protected void agregarCelda(Celda celda) throws IngresoInvalidoException {
        if (celda == null) {
            throw new IngresoInvalidoException("Debe seleccionar una celda valida");
        }
        if (celdas.size() >= getTamanio()) {
            throw new IngresoInvalidoException("El barco ya alcanzó su capacidad máxima");
        }
        if (celdas.contains(celda)) {
            throw new IngresoInvalidoException("El barco ya tiene una parte ubicada en esa celda.");
        }
        celda.ponerBarco(this);
        celdas.add(celda);
    }
}
