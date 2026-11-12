package ort.da.obligatorio.modelo;

import java.util.ArrayList;

public class Flota {

    private ArrayList<Barco> barcos;
    // Esta porque se necesita guardar el orden cronologico de las bajas
    private ArrayList<Barco> barcosHundidos = new ArrayList<>();

    private static final int MAX_POR_TIPO = 6;

    public Flota(ArrayList<Barco> barcos) throws IngresoInvalidoException {
        this.barcos = barcos;
        validarFlota();
    }

    public ArrayList<Barco> getBarcosHundidos() {
        return barcosHundidos;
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
            throw new IngresoInvalidoException("La flota debe contener al menos un barco.");
        for (Barco b : barcos) {
            if (cantidadPorTipo(b.getTipo()) > MAX_POR_TIPO) {
                throw new IngresoInvalidoException(
                        "No se pueden ingresar más de " + MAX_POR_TIPO + " unidades de " + b.getNombre());
            }
        }

    }

    private int cantidadPorTipo(TipoBarco tb) {
        int cantPorTipo = 0;
        for (Barco barco : barcos) {
            if (barco.getTipo() == tb) {
                cantPorTipo++;
            }
        }
        return cantPorTipo;
    }


    private void agregarBarcoHundido(Barco b) {
        barcosHundidos.add(b);
    }

    public boolean estaHundida() {
        for (Barco barco : barcos) {
            if (!barco.estaHundido()) {
                return false;
            }
        }
        return true;
    }

    // para saber si estan todos posicionados o falta alguno
    public boolean barcosPosicionados() {
        for (Barco barco : barcos) {
            if (!barco.estaUbicado()) {
                return false;
            }
        }
        return true;
    }


}
