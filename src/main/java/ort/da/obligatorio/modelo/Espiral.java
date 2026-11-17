package ort.da.obligatorio.modelo;

public class Espiral extends Tactica {

    public Espiral(TipoTactica tipoTactica) {
        super(tipoTactica);

    }

    @Override
    public Celda proximoDisparo(Oceano oceano) throws IngresoInvalidoException {

        Celda[][] matriz = oceano.getMatriz();
        int filas = oceano.getCantCeldasV();
        int columnas = oceano.getCantCeldasH();
        int fila = (filas - 1) / 2;
        int columna = (columnas - 1) / 2;
        int[][] direcciones = { { 0, 1 }, { -1, 0 }, { 0, -1 }, { 1, 0 } };
        int longitud = 1;
        int visitadas = 0;

        if (!matriz[fila][columna].isDisparada())
            return matriz[fila][columna];

        while (visitadas < filas * columnas) {
            for (int d = 0; d < 4; d++) {
                for (int paso = 0; paso < longitud; paso++) {
                    fila += direcciones[d][0];
                    columna += direcciones[d][1];

                    if (fila >= 0 && fila < filas && columna >= 0 && columna < columnas) {
                        visitadas++;
                        if (!matriz[fila][columna].isDisparada())
                            return matriz[fila][columna];
                    }
                }
                if (d % 2 == 1)
                    longitud++;
            }
        }
        return null;
    }
}
