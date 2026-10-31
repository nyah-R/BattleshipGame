package ort.da.obligatorio.presentador;

import java.util.ArrayList;
import java.util.List;

import ort.da.obligatorio.modelo.TipoBarco;

public class TipoBarcoDTO {

    private String nombre;
    private int tamanio;

    public TipoBarcoDTO(TipoBarco tb) {
        this.nombre = tb.getNombre();
        this.tamanio = tb.getTamanio();
    }

    public String getNombre() {
        return nombre;
    }

    public int getTamanio() {
        return tamanio;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setTamanio(int tamanio) {
        this.tamanio = tamanio;
    }

    public static List<TipoBarcoDTO> listaDTOs(ArrayList<TipoBarco> listaBarcos) {
        ArrayList<TipoBarcoDTO> dtos = new ArrayList<>();
        for (TipoBarco tb : listaBarcos) {
            dtos.add(new TipoBarcoDTO(tb));
        }
        return dtos;
    }

}
