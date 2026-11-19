package ort.da.obligatorio.presentador;

public class EstadisticaDTO {

    private int batallasGanadas;
    private int batallasPerdidas;
    private int exitoDeCampania;
    private int totalBatallas;

    public EstadisticaDTO(int batallasGanadas, int batallasPerdidas, int exitoDeCampania, int totalBatallas) {
        this.batallasGanadas = batallasGanadas;
        this.batallasPerdidas = batallasPerdidas;
        this.exitoDeCampania = exitoDeCampania;
        this.totalBatallas = totalBatallas;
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

    public int getTotalBatallas() {
        return totalBatallas;
    }

}
