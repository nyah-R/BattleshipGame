package ort.da.obligatorio.modelo;

import java.util.ArrayList;

public class SistemaBatalla {

    private ArrayList<Batalla> batallas = new ArrayList<>();
    private ArrayList<TipoBarco> tipoBarcos = new ArrayList<>();
    private ArrayList<TipoTactica> tipoTacticas = new ArrayList<>();

    public ArrayList<Batalla> getBatallas() {
        return batallas;
    }

    public ArrayList<TipoBarco> getTipoBarcos() {
        return tipoBarcos;
    }

    public ArrayList<TipoTactica> getTipoTacticas() {
        return tipoTacticas;
    }

    // Agregados

    public void agregarTipoBarco(String nombre, int tamanio) {
        tipoBarcos.add(new TipoBarco(nombre, tamanio));
    }

    public void agregarTipoTactica(String nombre) {
        tipoTacticas.add(new TipoTactica(nombre));
    }

    // falta agregarBatalla (hay que ver si con objeto entero o atributos)
}
