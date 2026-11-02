package ort.da.obligatorio.modelo;

public class JugadorHumano extends Jugador {

    private Batalla batalla;

    public JugadorHumano(Oceano oceano) {
        super(oceano);
    }

    public Batalla getBatalla() {
        return batalla;
    }



}
