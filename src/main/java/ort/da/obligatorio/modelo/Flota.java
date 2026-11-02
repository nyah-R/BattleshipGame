package ort.da.obligatorio.modelo;

import java.util.ArrayList;

public class Flota {

    private ArrayList<Barco> barcos = new ArrayList<>();

    private static final int MAX_POR_TIPO = 6;

    public ArrayList<Barco> getBarcos() {
        return barcos;
    }

    // Suma los tamaños de todos los barcos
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

    public void validarFlota() throws IngresoInvalidoException {
        if (barcos.isEmpty())
            throw new IngresoInvalidoException("La flota debe tener al menos un barco");
        for (Barco b : barcos) {
            if (cantidadPorTipo(b) > MAX_POR_TIPO) {
                throw new IngresoInvalidoException("No se pueden ingresar más de " + MAX_POR_TIPO
                        + " unidades de " + b.getNombre());
            }
        }

    }

    public void agregarBarcos() {
        
    }

    private int cantidadPorTipo(Barco b) {
        int cantPorTipo = 0;
        for (Barco barco : barcos) {
            if (barco.getTipo() == b.getTipo()) {
                cantPorTipo++;
            }
        }
        return cantPorTipo;
    }
}
