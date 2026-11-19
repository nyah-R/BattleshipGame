package ort.da.obligatorio.presentador;

import java.util.ArrayList;
import java.util.List;

import ort.da.obligatorio.modelo.Barco;
import ort.da.obligatorio.modelo.Orientacion;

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

    public static String bajas(List<Barco> barcosHundidos) {
        String texto = "";
        for (Barco b : barcosHundidos) {
            texto += "{" + b.getTamanio() + "} ";
        }
        return texto.trim();
    }

    public static String leyenda(List<Barco> sinUbicar, Orientacion orientacion) {
        String texto = "Batalla preparada";
        if (!sinUbicar.isEmpty()) {
            texto = "Posicione su " + sinUbicar.get(0).getNombre().toLowerCase()
                    + " en forma " + orientacion.name().toLowerCase();
        }
        return texto;
    }
}
