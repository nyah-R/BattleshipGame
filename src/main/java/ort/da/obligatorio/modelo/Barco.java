package ort.da.obligatorio.modelo;

import java.util.ArrayList;

public class Barco {

    private TipoBarco tipo;
    private ArrayList<Celda> celdas = new ArrayList<>();

    // sin celdas al inicio, aun no esta posicionado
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
        celda.setBarco(this);
        celdas.add(celda);
    }
}
