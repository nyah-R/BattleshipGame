package ort.da.obligatorio.modelo;

public class Espiral extends Tactica {

    public Espiral(TipoTactica tipoTactica) {
        super(tipoTactica);
    }

    @Override
    public Celda proximoDisparo(Oceano oceano) throws IngresoInvalidoException {

        int filas = oceano.getCantCeldasV();
        int columnas = oceano.getCantCeldasH();

        // Comenzar desde el centro del océano
        int fila = (filas - 1) / 2;
        int columna = (columnas - 1) / 2;
        Celda celda = oceano.getCelda(fila, columna);

        int[][] direcciones = {
                { 0, 1 },
                { -1, 0 },
                { 0, -1 },
                { 1, 0 } };

        int longitud = 1;
        int visitadas = 1; // porque ya cuenta la central (fila, columna)

        // disparo a la central si todavia no esta
        if (!celda.isDisparada()) {
            return celda;
        }

        while (visitadas < filas * columnas) {
            for (int direccion = 0; direccion < 4; direccion++) {
                for (int paso = 0; paso < longitud; paso++) {

                    fila += direcciones[direccion][0];
                    columna += direcciones[direccion][1];

                    Boolean dentroDelOceano = oceano.estaEnTablero(fila, columna);
                    if (dentroDelOceano) {
                        visitadas++;
                        Celda celdaActual = oceano.getCelda(fila, columna);
                        if (!celdaActual.isDisparada()) {
                            return celdaActual;
                        }
                    }
                }

                if (direccion % 2 == 1) {
                    longitud++;
                }

            }
        }
        return null;
    }
}
