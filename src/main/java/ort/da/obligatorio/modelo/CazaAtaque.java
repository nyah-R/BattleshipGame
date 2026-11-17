package ort.da.obligatorio.modelo;

import java.util.ArrayList;
import java.util.List;

public class CazaAtaque extends Tactica {

    public CazaAtaque(TipoTactica tipoTactica) {
        super(tipoTactica);

    }

    @Override
    public Celda proximoDisparo(Oceano oceano) throws IngresoInvalidoException {

        Celda[][] matriz = oceano.getMatriz();
        int filas = oceano.getCantCeldasV();
        int columnas = oceano.getCantCeldasH();
        int[][] direcciones = { { 0, 1 }, { 1, 0 }, { 0, -1 }, { -1, 0 } };

        // Continuar en la dirección de impactos consecutivos
        for (int f = 0; f < filas; f++) {
            for (int c = 0; c < columnas; c++) {
                Celda celda = matriz[f][c];
                if (!impactoPendiente(celda))
                    continue;

                for (int[] dir : direcciones) {
                    int nf = f + dir[0], nc = c + dir[1];
                    if (nf < 0 || nf >= filas || nc < 0 || nc >= columnas)
                        continue;

                    Celda vecina = matriz[nf][nc];
                    if (impactoPendiente(vecina) && celda.getBarco() == vecina.getBarco()) {
                        Celda siguiente = disponible(matriz, nf + dir[0], nc + dir[1]);
                        if (siguiente != null)
                            return siguiente;

                        siguiente = disponible(matriz, f - dir[0], c - dir[1]);
                        if (siguiente != null)
                            return siguiente;
                    }
                }
            }
        }

        // Investigar alrededor de los impactos pendientes
        for (int f = 0; f < filas; f++) {
            for (int c = 0; c < columnas; c++) {
                if (!impactoPendiente(matriz[f][c]))
                    continue;

                for (int[] dir : direcciones) {
                    Celda siguiente = disponible(matriz, f + dir[0], c + dir[1]);
                    if (siguiente != null)
                        return siguiente;
                }
            }
        }

        // Modo caza: elegir aleatoriamente
        List<Celda> disponibles = new ArrayList<>();
        for (Celda[] fila : matriz) {
            for (Celda celda : fila) {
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

    private Celda disponible(Celda[][] matriz, int fila, int columna) {
        if (fila < 0 || fila >= matriz.length ||
                columna < 0 || columna >= matriz[0].length)
            return null;

        Celda celda = matriz[fila][columna];
        return celda.isDisparada() ? null : celda;
    }
}
