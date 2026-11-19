
package ort.da.obligatorio.presentador;

import java.util.ArrayList;
import java.util.List;

import ort.da.obligatorio.modelo.Celda;

public class CeldaDTO {

    public static List<ValorDto> listaDTOs(List<Celda> celdas) {
        List<ValorDto> dtos = new ArrayList<>();
        for (Celda c : celdas) {
            dtos.add(new ValorDto(c.getFila(), c.getColumna(), valorDe(c)));
        }
        return dtos;
    }

    // para transformarlo
    private static String valorDe(Celda c) {
        switch (c.getSituacion()) {
            case IMPACTO:
                return "impacto";
            case AGUA:
                return "agua";
            default:
                return "barco";
        }
    }
}
