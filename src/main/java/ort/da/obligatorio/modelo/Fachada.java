package ort.da.obligatorio.modelo;

import java.util.ArrayList;
import java.util.List;

import ort.da.obligatorio.observador.Observable;

public class Fachada extends Observable {

    public enum Eventos {
        cambioListaBatallasSistema,
        cambioBatalla
    }

    private static Fachada instancia;
    private SistemaBatalla sBatalla = new SistemaBatalla();

    private Fachada() {
    }

    public static synchronized Fachada getInstancia() {
        if (instancia == null) {
            instancia = new Fachada();
        }
        return instancia;
    }

    public ArrayList<Batalla> getBatallas() {
        return sBatalla.getBatallas();
    }

    public ArrayList<TipoBarco> getTipoBarcos() {
        return sBatalla.getTipoBarcos();
    }

    public ArrayList<TipoTactica> getTipoTacticas() {
        return sBatalla.getTipoTacticas();
    }

    public int batallasGanadas() {
        return sBatalla.batallasGanadas();
    }

    public int batallasPerdidas() {
        return sBatalla.batallasPerdidas();
    }

    public int exitoDeCampania() {
        return sBatalla.exitoDeCampania();
    }

    public int totalBatallas() {
        return sBatalla.totalBatallas();
    }

    public void agregarTipoTactica(String nombre) {
        sBatalla.agregarTipoTactica(nombre);
    }

    public void agregarTipoBarco(String nombre, int tamanio) {
        sBatalla.agregarTipoBarco(nombre, tamanio);
    }

    public Batalla crearBatalla(String nom, TipoTactica tac, int celdasH, int celdasV, List<Integer> cantidades)
            throws IngresoInvalidoException {
        return sBatalla.crearBatalla(nom, tac, celdasH, celdasV, cantidades);
    }

    public Batalla buscarBatalla(String nombre) throws IngresoInvalidoException {
        return sBatalla.buscarBatalla(nombre);
    }

}
