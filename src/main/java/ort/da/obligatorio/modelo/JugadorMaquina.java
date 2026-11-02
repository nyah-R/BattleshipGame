package ort.da.obligatorio.modelo;

public class JugadorMaquina extends Jugador {

    private Tactica tactica;
    private Batalla batalla;

    public JugadorMaquina(Oceano oceano, Tactica tactica) {
        super(oceano);
        this.tactica = tactica;
    }

    public Tactica getTactica() {
        return tactica;
    }

    public Batalla getBatalla() {
        return batalla;
    }



}
