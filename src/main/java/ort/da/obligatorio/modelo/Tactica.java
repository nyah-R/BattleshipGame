package ort.da.obligatorio.modelo;

public abstract class Tactica {

    private TipoTactica tipoTactica;

    public Tactica(TipoTactica tipoTactica) {
        this.tipoTactica = tipoTactica;
    }


    public TipoTactica getTipoTactica() {
        return tipoTactica;
    }

    // public abstract void validarTactica() throws IngresoInvalidoException; //cheuqear nombre

}
