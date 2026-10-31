package ort.da.obligatorio.modelo;

public class Precarga {

    public static void cargar() {

        Fachada fachada = Fachada.getInstancia();

        fachada.agregarTipoBarco("Portaaviones", 5);
        fachada.agregarTipoBarco("Acorazado", 4);
        fachada.agregarTipoBarco("Crucero", 3);
        fachada.agregarTipoBarco("Submarino", 2);
        fachada.agregarTipoBarco("Destructor", 1);

        fachada.agregarTipoTactica("Secuencial");
        fachada.agregarTipoTactica("Espiral");
        fachada.agregarTipoTactica("CazaAtaque");
    }
}
