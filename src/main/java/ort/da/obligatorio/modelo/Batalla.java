package ort.da.obligatorio.modelo;

public class Batalla {

    private String nombreBatalla;
    private Tactica tactica;
    private Jugador ganador;
    private Jugador jugadorHumano;
    private Jugador jugadorMaquina;
    // lista ronda agregar y estado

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
