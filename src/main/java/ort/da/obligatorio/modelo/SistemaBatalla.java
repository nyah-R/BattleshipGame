package ort.da.obligatorio.modelo;

import java.util.ArrayList;

public class SistemaBatalla {

    private ArrayList<Batalla> batallas = new ArrayList<>();
    private ArrayList<TipoBarco> tipoBarcos = new ArrayList<>();

    public void agregarTipoBarco(String nombre, int tamanio) {
        tipoBarcos.add(new TipoBarco(nombre, tamanio));
    }

    
}
