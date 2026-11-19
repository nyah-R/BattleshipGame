package ort.da.obligatorio.modelo;

import java.util.ArrayList;
import java.util.List;

public class CazaAtaque extends Tactica {

    public CazaAtaque(TipoTactica tipoTactica) {
        super(tipoTactica);

    }

    @Override
    public Celda proximoDisparo(Oceano oceano) throws IngresoInvalidoException {

        int filas = oceano.getCantCeldasV();
        int columnas = oceano.getCantCeldasH();
        int[][] direcciones = { { 0, 1 }, { 1, 0 }, { 0, -1 }, { -1, 0 } };

        // Continuar en la dirección de impactos consecutivos
        for (int f = 0; f < filas; f++) {
            for (int c = 0; c < columnas; c++) {
                Celda celda = oceano.getCelda(f, c);
                if (!impactoPendiente(celda))
                    continue;

                for (int[] dir : direcciones) {
                    int nf = f + dir[0], nc = c + dir[1];
                    if (nf < 0 || nf >= filas || nc < 0 || nc >= columnas)
                        continue;

                    Celda vecina = oceano.getCelda(nf, nc);
                    if (impactoPendiente(vecina) && celda.getBarco() == vecina.getBarco()) {
                        Celda siguiente = disponible(oceano, nf + dir[0], nc + dir[1]);
                        if (siguiente != null)
                            return siguiente;

                        siguiente = disponible(oceano, f - dir[0], c - dir[1]);
                        if (siguiente != null)
                            return siguiente;
                    }
                }
            }
        }

        // Investigar alrededor de los impactos pendientes
        for (int f = 0; f < filas; f++) {
            for (int c = 0; c < columnas; c++) {
                if (!impactoPendiente(oceano.getCelda(f, c)))
                    continue;

                for (int[] dir : direcciones) {
                    Celda siguiente = disponible(oceano, f + dir[0], c + dir[1]);
                    if (siguiente != null)
                        return siguiente;
                }
            }
        }

        // Modo caza: elegir aleatoriamente
        List<Celda> disponibles = new ArrayList<>();
        for (int f = 0; f < filas; f++) {
            for (int c = 0; c < columnas; c++) {
                Celda celda = oceano.getCelda(f, c);
                if (!celda.isDisparada())
                    disponibles.add(celda);
            }
        }
        if (disponibles.isEmpty())
            return null;

        return disponibles.get((int) (Math.random() * disponibles.size()));
    }

    private boolean impactoPendiente(Celda celda) {
        return celda.esImpacto() && !celda.getBarco().estaHundido();
    }

    private Celda disponible(Oceano oceano, int fila, int columna) throws IngresoInvalidoException {
        if (!oceano.estaEnTablero(fila, columna))
            return null;
        Celda celda = oceano.getCelda(fila, columna);
        if (celda.isDisparada())
            return null;
        return celda;
    }

}
