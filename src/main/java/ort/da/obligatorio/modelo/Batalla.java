package ort.da.obligatorio.modelo;

import java.util.List;

public class Batalla {

    private String nombreBatalla;
    private JugadorHumano jugadorHumano;
    private JugadorMaquina jugadorMaquina;
    private EstadoBatalla estado;
    private int numeroRonda;

    public Batalla(String nombreBatalla, TipoTactica tt, int celdasH, int celdasV, List<Integer> cantidades,
            List<TipoBarco> tipoBarcos) throws IngresoInvalidoException {
        this.nombreBatalla = nombreBatalla;
        this.jugadorHumano = new JugadorHumano(celdasH, celdasV, cantidades, tipoBarcos);
        Tactica tactica = FabricaTacticas.crearTactica(tt);
        this.jugadorMaquina = new JugadorMaquina(celdasH, celdasV, cantidades, tipoBarcos, tactica);
        estado = new EstadoPreparacion(this);
        this.numeroRonda = 1;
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

    public int getNumeroRonda() {
        return numeroRonda;
    }

    public String getNombreEstado() {
        return estado.getNombre();
    }

    public int getCantCeldasH() {
        return jugadorHumano.getCantCeldasH();
    }

    public int getCantCeldasV() {
        return jugadorHumano.getCantCeldasV();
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

    protected void cambiarEstado(EstadoBatalla estado) {
        this.estado = estado;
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

    public boolean tieneNombre(String nombre) {
        return nombreBatalla.equals(nombre);
    }

    public static String asignarNombre() {
        String letras = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String nombre = "";
        for (int i = 0; i < 6; i++) {
            int posicion = (int) (Math.random() * 26); // Math.random devuelve número decimal entre 0.0 y 0.999...
            nombre = nombre + letras.charAt(posicion);
        }
        return nombre;
    }

    public void ubicarBarco(int fila, int columna, Orientacion orientacion)
            throws IngresoInvalidoException {
        estado.ubicarBarco(fila, columna, orientacion);
    }

    protected void ubicarBarcoHumano(int fila, int columna, Orientacion orientacion)
            throws IngresoInvalidoException {
        jugadorHumano.ubicarBarco(fila, columna, orientacion);
    }

    public boolean estaEnPreparacion() {
        return estado.estaEnPreparacion();
    }

    public List<Barco> getBarcosSinUbicar() {
        return jugadorHumano.getBarcosSinUbicar();
    }
}
