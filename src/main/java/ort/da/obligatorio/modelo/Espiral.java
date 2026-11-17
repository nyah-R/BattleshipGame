package ort.da.obligatorio.modelo;

public class Espiral extends Tactica {

    public Espiral(TipoTactica tipoTactica) {
        super(tipoTactica);
    }

    @Override
    public Celda proximoDisparo(Oceano oceano) throws IngresoInvalidoException {

        int filas = oceano.getCantCeldasV();
        int columnas = oceano.getCantCeldasH();
        int fila = (filas - 1) / 2;
        int columna = (columnas - 1) / 2;
        Celda celda = oceano.getCelda(fila, columna);
        int[][] direcciones = { { 0, 1 }, { -1, 0 }, { 0, -1 }, { 1, 0 } };
        int longitud = 1;
        int visitadas = 0;

        if (!celda.isDisparada()) {
            return celda;
        }

        while (visitadas < filas * columnas) {
            for (int d = 0; d < 4; d++) {
                for (int paso = 0; paso < longitud; paso++) {
                    fila += direcciones[d][0];
                    columna += direcciones[d][1];

                    if (fila >= 0 && fila < filas && columna >= 0 && columna < columnas) {
                        visitadas++;
                        if (!celda.isDisparada())
                            return celda;
                    }
                }
                if (d % 2 == 1)
                    longitud++;
            }
        }
        return null;
    }
}
