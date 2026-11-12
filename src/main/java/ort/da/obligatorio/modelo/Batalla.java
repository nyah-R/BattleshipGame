package ort.da.obligatorio.modelo;

import java.util.ArrayList;

public class Batalla {

    private String nombreBatalla;
    private Jugador jugadorHumano;
    private Jugador jugadorMaquina;
    private EstadoBatalla estado;
    private ArrayList<Ronda> rondas = new ArrayList<>();

    public Batalla(String nombreBatalla, Jugador jugadorHumano, Jugador jugadorMaquina) {
        this.nombreBatalla = nombreBatalla;
        this.jugadorHumano = jugadorHumano;
        this.jugadorMaquina = jugadorMaquina;
        estado = new EstadoPreparacion(this);
    }

    public String getNombreBatalla() {
        return nombreBatalla;
    }

    public Jugador getJugadorHumano() {
        return jugadorHumano;
    }

    public Jugador getJugadorMaquina() {
        return jugadorMaquina;
    }

    public String getNombreEstado() {
        return estado.getNombre();
    }

    public int cantCeldasSanasPropias() {
        return jugadorHumano.cantCeldasSanas();
    }

    public int cantCeldasFlotaPropia() {
        return jugadorHumano.cantCeldasFlota();
    }

    public int cantCeldasSanasEnemigas() {
        return jugadorMaquina.cantCeldasSanas();
    }

    public int cantCeldasFlotaEnemiga() {
        return jugadorMaquina.cantCeldasFlota();
    }

    public int getCantCeldasH() {
        return jugadorHumano.getCantCeldasH();
    }

    public int getCantCeldasV() {
        return jugadorHumano.getCantCeldasV();
    }

    protected void cambiarEstado(EstadoBatalla estado) {
        this.estado = estado;
    }

    protected  ArrayList<Ronda> getRondas() {
        return rondas;
    }

    @Override
    public boolean equals(Object obj) {
        Batalla other = (Batalla) obj;
        return this.nombreBatalla.equalsIgnoreCase(other.getNombreBatalla());
    }

    private void asignarNombre() {
        String letras = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String nombre = "";
        for (int i = 0; i < 6; i++) {
            int posicion = (int) (Math.random() * 26); // Math.random devuelve número decimal entre 0.0 y 0.999...
            nombre = nombre + letras.charAt(posicion);
        }
        this.nombreBatalla = nombre;
    }

    public void validar() {
        if (this.nombreBatalla == null || this.nombreBatalla.isBlank()) {
            asignarNombre();
        }

    }

    public Jugador getGanador() {
        return estado.getGanador();
    }

    public boolean esGanada() {
        return getGanador() == jugadorHumano;
    }

    public boolean esPerdida() {
        return getGanador() == jugadorMaquina;
    }

}
