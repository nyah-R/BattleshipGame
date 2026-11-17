
package ort.da.obligatorio.presentador;

import java.util.ArrayList;
import java.util.List;

import ort.da.obligatorio.modelo.Celda;

public class CeldaDTO {

    public static List<ValorDto> listaDTOs(List<Celda> celdas, String valor) {
        List<ValorDto> dtos = new ArrayList<>();
        for (Celda c : celdas) {
            dtos.add(new ValorDto(c.getFila(), c.getColumna(), valor));
        }
        return dtos;
    }
}
