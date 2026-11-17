package ort.da.obligatorio.presentador;

import java.util.ArrayList;
import java.util.List;

import ort.da.obligatorio.modelo.Barco;

public class BarcoDTO {

    private String nombre;

    public BarcoDTO(Barco barco) {
        nombre = barco.getNombre();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public static List<BarcoDTO> listaDTOs(List<Barco> listaBarcos) {
        ArrayList<BarcoDTO> dtos = new ArrayList<>();
        for (Barco b : listaBarcos) {
            dtos.add(new BarcoDTO(b));
        }
        return dtos;
    }
}
