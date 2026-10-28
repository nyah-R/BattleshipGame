package ort.da.obligatorio.modelo;

public class Fachada {

    private static Fachada instancia;
    private SistemaBatalla sBatalla = new SistemaBatalla();

    private Fachada() {
        // constructor privado
    }

    public static synchronized Fachada getInstancia() {
        if (instancia == null) {
            instancia = new Fachada();
        }
        return instancia;
    }

    public void agregarTipoBarco(String nombre, int tamanio) {
        sBatalla.agregarTipoBarco(nombre, tamanio);
    }
}
