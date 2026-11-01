package ort.da.obligatorio.modelo;

public abstract class Tactica {

    private String nombre;
    private TipoTactica tipoTactica; // hay que ver como guardar las diferentes estrategias, que atributo

    public String getNombre() {
        return nombre;
    }
    public TipoTactica getTipoTactica() {
        return tipoTactica;
    }

    public abstract void validarTactica() throws IngresoInvalidoException; //cheuqear nombre
}
