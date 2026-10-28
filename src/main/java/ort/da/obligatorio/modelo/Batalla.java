package ort.da.obligatorio.modelo;

import java.util.ArrayList;

public class Batalla {

    private String nombreBatalla;
    private Tactica tactica;
    private Jugador ganador;
    private Jugador jugadorHumano;
    private Jugador jugadorMaquina;
    private Estado estado;
    private ArrayList<Ronda> rondas = new ArrayList<>();

    public String getNombreBatalla() {
        return nombreBatalla;
    }

    public Tactica getTactica() {
        return tactica;
    }

    public Jugador getGanador() {
        return ganador;
    }

    public Jugador getJugadorHumano() {
        return jugadorHumano;
    }

    public Jugador getJugadorMaquina() {
        return jugadorMaquina;
    }

    public Estado getEstado() {
        return estado;
    }

    public ArrayList<Ronda> getRondas() {
        return rondas;
    }

    @Override
    public boolean equals(Object obj) {
        Batalla other = (Batalla) obj;
        return this.nombreBatalla.equalsIgnoreCase(other.getNombreBatalla());
    }

    private void asignarNombre() {

    }

    public void validar() {
        if (this.nombreBatalla.isBlank()) {
            asignarNombre();
        }

    }

}
