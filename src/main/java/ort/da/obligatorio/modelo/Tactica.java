package ort.da.obligatorio.modelo;

public abstract class Tactica {

    private TipoTactica tipoTactica;

    public Tactica(TipoTactica tipoTactica) {
        this.tipoTactica = tipoTactica;
    }

    public TipoTactica getTipoTactica() {
        return tipoTactica;
    }

    public abstract Celda proximoDisparo(Oceano oponente) throws IngresoInvalidoException;
}
