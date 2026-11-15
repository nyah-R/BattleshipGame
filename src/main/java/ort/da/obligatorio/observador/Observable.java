package ort.da.obligatorio.observador;

import java.util.ArrayList;
import java.util.List;

public class Observable {

    private ArrayList<Observador> observadores = new ArrayList<>();

    public void agregarObservador(Observador o) {
        if (!observadores.contains(o)) {
            observadores.add(o);
        }
    }

    public void quitarObservador(Observador o) {
        observadores.remove(o);
    }

    public void notificar(Object evento) {
        List<Observador> copia = new ArrayList<>(observadores);
        for (Observador observador : copia) {
            try {
                // (this = el que esta heredando este codigo)
                observador.actualizar(evento, this);
            } catch (Exception e) {
                System.err.println("Error al notificar evento: " + e.getMessage());
                e.printStackTrace();
            }

        }
    }
}
