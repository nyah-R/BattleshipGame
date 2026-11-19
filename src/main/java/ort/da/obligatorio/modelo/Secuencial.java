package ort.da.obligatorio.modelo;

public class Secuencial extends Tactica {

    public Secuencial(TipoTactica tipoTactica) {
        super(tipoTactica);

    }

    // no guarda la celda anterior, en cambio pregunta si esta disparada
    @Override
    public Celda proximoDisparo(Oceano oponente) throws IngresoInvalidoException {
        for (int f = 0; f < oponente.getCantCeldasV(); f++) {
            for (int c = 0; c < oponente.getCantCeldasH(); c++) {
                Celda celda = oponente.getCelda(f, c);
                if (!celda.isDisparada()) {
                    return celda;
                }
            }
        }
        throw new IngresoInvalidoException("No quedan celdas por disparar");
    }

}
