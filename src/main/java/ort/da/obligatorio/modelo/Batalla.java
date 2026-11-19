package ort.da.obligatorio.modelo;

import java.util.List;

import ort.da.obligatorio.observador.Observable;

public class Batalla extends Observable {

    public enum Eventos {
        cambioFlota,
        cambioEstado,
        disparoRealizado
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

    public Jugador getGanador() {
        return estado.getGanador();
    }

    public boolean esGanadaMaquina() {
        return getGanador() == jugadorMaquina;
    }

    public boolean esPerdidaMaquina() {
        return getGanador() == jugadorHumano;
    }

    protected void cambiarEstado(EstadoBatalla estado) {
        this.estado = estado;
        notificar(Eventos.cambioEstado);
        Fachada.getInstancia().notificar(Fachada.Eventos.cambioBatalla);
    }

    private void finalizar() {
        cambiarEstado(new EstadoFinalizada(this));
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
        notificar(Eventos.cambioFlota);
    }

    // -----------------------Cambios Estado ---------------------------

    public void librarBatalla() throws IngresoInvalidoException {
        estado.librarBatalla();
    }

    protected void iniciarCombate() throws IngresoInvalidoException {
        if (!jugadorHumano.barcosPosicionados()) {
            throw new IngresoInvalidoException("Debe posicionar todos sus barcos primero");
        }
        jugadorMaquina.ubicarFlotaAleatoria();
        cambiarEstado(new EstadoCombate(this));
    }

    // -------------------------------------------------------------

    public synchronized void disparar(int fila, int col) throws IngresoInvalidoException {
        estado.disparar(fila, col);
    }

    // la usa el estado
    protected void ejecutarDisparos(int fila, int col) throws IngresoInvalidoException {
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
        notificar(Eventos.disparoRealizado);
        Fachada.getInstancia().notificar(Fachada.Eventos.cambioBatalla);
    }

    // ------------------------Información----------------------------------

    // depende del estado
    public List<Celda> celdasAguasEnemigas() {
        Oceano oceanoEnemigo = jugadorMaquina.getOceano();
        List<Celda> celdas = oceanoEnemigo.getCeldasVisiblesParaOponente();
        if (estado.revelaFlotaEnemiga()) {
            celdas.addAll(oceanoEnemigo.getCeldasSinDescubrir());
        }
        return celdas;
    }

    // solo para la vista
    public boolean estaEnPreparacion() {
        return estado.estaEnPreparacion();
    }

}
