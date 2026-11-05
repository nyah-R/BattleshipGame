package ort.da.obligatorio.observador;

import java.util.ArrayList;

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
        for (Observador observador : observadores) {
        observador.actualizar(evento, this);
        }
    }
}
