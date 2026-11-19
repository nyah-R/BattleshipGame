package ort.da.obligatorio.presentador;

public class EstadisticaDTO {

    private int batallasGanadas;
    private int batallasPerdidas;
    private int exitoDeCampania;

    public EstadisticaDTO(int batallasGanadas, int batallasPerdidas, int exitoDeCampania) {
        this.batallasGanadas = batallasGanadas;
        this.batallasPerdidas = batallasPerdidas;
        this.exitoDeCampania = exitoDeCampania;
    }

    public int getBatallasGanadas() {
        return batallasGanadas;
    }

    public int getBatallasPerdidas() {
        return batallasPerdidas;
    }

    public int getExitoDeCampania() {
        return exitoDeCampania;
    }



}
