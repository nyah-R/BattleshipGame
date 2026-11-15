package ort.da.obligatorio.modelo;

import java.util.List;

import ort.da.obligatorio.observador.Observable;

public class Batalla extends Observable {

    public enum Eventos {
        cambioFlotaPropia,
        cambioEstado,
        cambioRonda
    }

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

    public Jugador getGanador() {
        return estado.getGanador();
    }

    public boolean esGanada() {
        return getGanador() == jugadorHumano;
    }

    public boolean esPerdida() {
        return getGanador() == jugadorMaquina;
    }

    protected void cambiarEstado(EstadoBatalla estado) {
        this.estado = estado;
    }

    // ------------ asignación de nombre y chequeo ---------------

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

    // -------------------------------------------------------------

    public void ubicarBarco(int fila, int columna, Orientacion orientacion)
            throws IngresoInvalidoException {
        estado.ubicarBarco(fila, columna, orientacion);
    }

    protected void ubicarBarcoHumano(int fila, int columna, Orientacion orientacion)
            throws IngresoInvalidoException {
        jugadorHumano.ubicarBarco(fila, columna, orientacion);
        notificar(Eventos.cambioFlotaPropia);
        avisarSala();
    }

    public boolean estaEnPreparacion() {
        return estado.estaEnPreparacion();
    }

    public List<Barco> getBarcosSinUbicar() {
        return jugadorHumano.getBarcosSinUbicar();
    }

    // para que no choquen 2 disparos casi a la vez
    public synchronized void disparar(int fila, int col) throws IngresoInvalidoException {
        estado.disparar(fila, col);
    }

    protected void ejecutarRonda(int fila, int col) throws IngresoInvalidoException {
        jugadorHumano.apuntar(fila, col);
        jugadorHumano.dispararA(jugadorMaquina);
        if (jugadorMaquina.perdio()) {
            finalizar();
        } else {
            jugadorMaquina.dispararA(jugadorHumano);
            if (jugadorHumano.perdio()) {
                finalizar();
            } else {
                numeroRonda++;
            }
        }
        notificar(Eventos.cambioRonda);
        avisarSala();
    }

    private void avisarSala() {
        Fachada.getInstancia().notificar(Fachada.Eventos.cambioListaBatallas);
    }

    private void finalizar() {
        cambiarEstado(new EstadoFinalizada(this));
        notificar(Eventos.cambioEstado);
    }

    public void librarBatalla() throws IngresoInvalidoException {
        estado.librarBatalla();
    }

    protected void iniciarCombate() throws IngresoInvalidoException {
        if (!jugadorHumano.barcosPosicionados()) {
            throw new IngresoInvalidoException("Debe posicionar todos sus barcos primero");
        }
        jugadorMaquina.ubicarFlotaAleatoria();
        cambiarEstado(new EstadoCombate(this));
        notificar(Eventos.cambioEstado);
        avisarSala();
    }

}
