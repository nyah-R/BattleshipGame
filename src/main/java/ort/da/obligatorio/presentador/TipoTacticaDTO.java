package ort.da.obligatorio.presentador;

import java.util.ArrayList;
import java.util.List;

import ort.da.obligatorio.modelo.TipoTactica;

public class TipoTacticaDTO {

    private String nombre;

    public TipoTacticaDTO(TipoTactica tt) {
        this.nombre = tt.getNombre();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public static List<TipoTacticaDTO> listaDTOs(ArrayList<TipoTactica> listaTacticas) {
        ArrayList<TipoTacticaDTO> dtos = new ArrayList<>();
        for (TipoTactica tt : listaTacticas) {
            dtos.add(new TipoTacticaDTO(tt));
        }
        return dtos;
    }
}
