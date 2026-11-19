package ort.da.obligatorio.modelo;

import java.util.ArrayList;
import java.util.List;

public class Flota {

    private ArrayList<Barco> barcos = new ArrayList<>();
    // Esta porque se necesita guardar el orden cronologico de las bajas
    private ArrayList<Barco> barcosHundidos = new ArrayList<>();

    private static final int MIN_POR_TIPO = 0;
    private static final int MAX_POR_TIPO = 6;

    public Flota(List<Integer> cantidades, List<TipoBarco> tipos) throws IngresoInvalidoException {
        validarCantidades(cantidades, tipos);
        crearBarcos(cantidades, tipos);
    }

    // ---------- Creacion y validacion ----------

    private void validarCantidades(List<Integer> cantidades, List<TipoBarco> tipos)
            throws IngresoInvalidoException {
        int total = 0;
        if (cantidades == null || cantidades.size() != tipos.size()) {
            throw new IngresoInvalidoException("Las cantidades de barcos son inválidas");
        }
        for (int i = 0; i < tipos.size(); i++) {
            Integer cant = cantidades.get(i);
            if (cant == null) {
                cant = 0;
                cantidades.set(i, 0);
            }
            if (cant < MIN_POR_TIPO || cant > MAX_POR_TIPO) {
                throw new IngresoInvalidoException("La cantidad de " + tipos.get(i).getNombre()
                        + " debe estar entre " + MIN_POR_TIPO + " y " + MAX_POR_TIPO
                        + " (ingresó " + cant + ")");
            }
            total += cant;
        }
        if (total == 0) {
            throw new IngresoInvalidoException("Debe ingresar al menos un barco");
        }
    }

    private void crearBarcos(List<Integer> cantidades, List<TipoBarco> tipos) {
        for (int i = 0; i < tipos.size(); i++) {
            for (int j = 0; j < cantidades.get(i); j++) {
                insertarOrdenado(new Barco(tipos.get(i)));
            }
        }
    }

    // mayor a menor tamaño
    private void insertarOrdenado(Barco nuevo) {
        int pos = 0;
        while (pos < barcos.size() && barcos.get(pos).getTamanio() >= nuevo.getTamanio()) {
            pos++;
        }
        barcos.add(pos, nuevo);
    }

    public void registrarHundimiento(Celda celda) {
        if (!celda.tieneBarco())
            return;
        Barco barco = celda.getBarco();
        if (barco.estaHundido())
            agregarBarcoHundido(barco);
    }

    // ---------- Consultas ----------

    public List<Barco> getBarcosHundidos() {
        return new ArrayList<>(barcosHundidos);
    }

    public int cantCeldasFlota() {
        int sumaCeldas = 0;
        for (Barco barco : barcos) {
            sumaCeldas += barco.getTamanio();
        }
        return sumaCeldas;
    }

    public int cantCeldasSanas() {
        int cant = 0;
        for (Barco barco : barcos) {
            cant += barco.cantCeldasIntactas();
        }
        return cant;
    }

    public boolean estaHundida() {
        for (Barco barco : barcos) {
            if (!barco.estaHundido()) {
                return false;
            }
        }
        return true;
    }

    public boolean barcosPosicionados() {
        for (Barco barco : barcos) {
            if (!barco.estaUbicado()) {
                return false;
            }
        }
        return true;
    }

    // ---------- Posicionamiento ----------

    public Barco obtenerSiguienteBarcoAUbicar() throws IngresoInvalidoException {
        for (Barco barco : barcos) {
            if (!barco.estaUbicado()) {
                return barco;
            }
        }
        throw new IngresoInvalidoException("Ya se ubicaron todos los barcos de la flota");
    }

    public List<Barco> getBarcosSinUbicar() {
        List<Barco> sinUbicar = new ArrayList<>();
        for (Barco barco : barcos) {
            if (!barco.estaUbicado()) {
                sinUbicar.add(barco);
            }
        }
        return sinUbicar;
    }

    protected void agregarBarcoHundido(Barco b) {
        if (!barcosHundidos.contains(b)) {
            barcosHundidos.add(b);
        }
    }
}
