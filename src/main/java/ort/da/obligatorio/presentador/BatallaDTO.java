package ort.da.obligatorio.presentador;

import java.util.ArrayList;
import java.util.List;

import ort.da.obligatorio.modelo.Batalla;

public class BatallaDTO {

    private String nombre;
    private String dimensiones;
    private String estado;
    private String integridadFlotaPropia;
    private String integridadFlotaEnemiga;

    public BatallaDTO(Batalla b) {
        this.nombre = b.getNombreBatalla();
        this.dimensiones = b.getCantCeldasH() + " x " + b.getCantCeldasV();
        this.estado = b.getNombreEstado();
        this.integridadFlotaPropia = b.cantCeldasSanasPropias() + " / " + b.cantCeldasFlotaPropia();
        this.integridadFlotaEnemiga = b.cantCeldasSanasEnemigas() + " / " + b.cantCeldasFlotaEnemiga();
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

    public static List<BatallaDTO> listaDTOs(ArrayList<Batalla> listaBatallas) {
        List<BatallaDTO> dtos = new ArrayList<>();
        for (Batalla batalla : listaBatallas) {
            dtos.add(new BatallaDTO(batalla));
        }
        return dtos;
    }

}
