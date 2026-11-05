package ort.da.obligatorio.modelo;

public class EstadoCombate extends EstadoBatalla {

    public EstadoCombate(Batalla batalla) {
        super(batalla, "EnCombate");
    }

    @Override
    public Jugador getGanador() {
        return null; // sin ganador mientras la batalla no finalizó
    }

}
