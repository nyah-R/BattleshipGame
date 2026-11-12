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

    public int cantCeldasSanas() {
        return oceano.cantCeldasSanas();
    }

    public int cantCeldasFlota() {
        return oceano.cantCeldasFlota();
    }

    public int getCantCeldasH() {
        return oceano.getCantCeldasH();
    }

    public int getCantCeldasV() {
        return oceano.getCantCeldasV();
    }

}
