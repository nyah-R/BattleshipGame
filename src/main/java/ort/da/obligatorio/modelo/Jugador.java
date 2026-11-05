package ort.da.obligatorio.modelo;

public abstract class Jugador {

    private Oceano oceano;

    public Jugador(Oceano oceano) {
        this.oceano = oceano;
    }

    public Oceano getOceano() {
        return oceano;
    }

    public boolean perdio() {
       return oceano.flotaHundida();
    }

}
