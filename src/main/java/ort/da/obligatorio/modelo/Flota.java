package ort.da.obligatorio.modelo;

import java.util.ArrayList;

public class Flota {

    private ArrayList<Barco> barcos = new ArrayList<>();

    public ArrayList<Barco> getBarcos() {
        return barcos;
    }

    public int cantCeldasFlota() {
        int sumaCeldas = 0;
        for (Barco barco : barcos) {
            sumaCeldas += barco.getTamanio();
        }
        return sumaCeldas;
    }

    public int cantCeldasSanas() {
        int cant = 0;
        for (Barco barco : barcos) {
            cant += barco.cantCeldasIntactas();
        }
        return cant;
    }

    public void validarFlota() {
        // pendiente
    }

}
