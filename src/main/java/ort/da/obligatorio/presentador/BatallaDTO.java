package ort.da.obligatorio.presentador;

import java.util.ArrayList;
import java.util.List;

import ort.da.obligatorio.modelo.Batalla;
import ort.da.obligatorio.modelo.Jugador;

public class BatallaDTO {

    private String nombre;
    private String dimensiones;
    private String estado;
    private String integridadFlotaPropia;
    private String integridadFlotaEnemiga;

    public BatallaDTO(Batalla b) {
        this.nombre = b.getNombreBatalla();
        this.dimensiones = b.getJugadorHumano().getOceano().getCantCeldasH() + " x "
                + b.getJugadorHumano().getOceano().getCantCeldasV();
        this.estado = b.getNombreEstado();
        this.integridadFlotaPropia = integridad(b.getJugadorHumano());
        this.integridadFlotaEnemiga = integridad(b.getJugadorMaquina());
    }

    public String getNombre() {
        return nombre;
    }

    public String getDimensiones() {
        return dimensiones;
    }

    public String getEstado() {
        return estado;
    }

    public String getIntegridadFlotaPropia() {
        return integridadFlotaPropia;
    }

    public String getIntegridadFlotaEnemiga() {
        return integridadFlotaEnemiga;
    }

    private String integridad(Jugador jugador) {
        return jugador.getFlota().cantCeldasSanas() + " / " + jugador.getFlota().cantCeldasFlota();

    }

    public static List<BatallaDTO> listaDTOs(ArrayList<Batalla> listaBatallas) {
        List<BatallaDTO> dtos = new ArrayList<>();
        for (Batalla batalla : listaBatallas) {
            dtos.add(new BatallaDTO(batalla));
        }
        return dtos;
    }

}
