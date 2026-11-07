package ort.da.obligatorio.modelo;

import java.util.ArrayList;
import java.util.List;

public class SistemaBatalla {

    private ArrayList<Batalla> batallas = new ArrayList<>();
    private ArrayList<TipoBarco> tipoBarcos = new ArrayList<>();
    private ArrayList<TipoTactica> tipoTacticas = new ArrayList<>();

    public ArrayList<Batalla> getBatallas() {
        return batallas;
    }

    public ArrayList<TipoBarco> getTipoBarcos() {
        return tipoBarcos;
    }

    public ArrayList<TipoTactica> getTipoTacticas() {
        return tipoTacticas;
    }

    public int batallasGanadas() {
        int contador = 0;
        for (Batalla batalla : batallas) {

        }
        return 0; // null
    }

    // Agregados

    public void agregarTipoBarco(String nombre, int tamanio) {
        tipoBarcos.add(new TipoBarco(nombre, tamanio));
    }

    public void agregarTipoTactica(String nombre) {
        tipoTacticas.add(new TipoTactica(nombre));
    }

    public Batalla crearBatalla(String nombre, TipoTactica tactica, int celdasH, int celdasV,
            List<Integer> cantidades) {
        // Batalla batalla = new Batalla();
        // creo una batalla, la valido ( por si no tiene nombre se le asigna)
        // chequeo que no este repetido el nombre?

        return null;
    }
}
