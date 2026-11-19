package ort.da.obligatorio.modelo;

import java.util.ArrayList;
import java.util.List;

public class SistemaBatalla {

    private ArrayList<Batalla> batallas = new ArrayList<>();
    private ArrayList<TipoBarco> tipoBarcos = new ArrayList<>();
    private ArrayList<TipoTactica> tipoTacticas = new ArrayList<>();

    public ArrayList<Batalla> getBatallas() {
        return batallas;
    }

    public ArrayList<TipoBarco> getTipoBarcos() {
        return tipoBarcos;
    }

    public ArrayList<TipoTactica> getTipoTacticas() {
        return tipoTacticas;
    }

    // -------------------- Estadisticas --------------------------------

    public int batallasGanadas() {
        int contador = 0;
        for (Batalla batalla : batallas) {
            if (batalla.esGanada()) {
                contador++;
            }
        }
        return contador;
    }

    public int batallasPerdidas() {
        int contador = 0;
        for (Batalla batalla : batallas) {
            if (batalla.esPerdida()) {
                contador++;
            }
        }
        return contador;
    }

    public int exitoDeCampania() {
        if (batallas.size() == 0) {
            return 0;
        }
        return batallasGanadas() * 100 / batallas.size();
    }

    public int totalBatallas() {
        return batallas.size();
    }
    
    // --------------------- Agregar / crear -----------------------------------

    public void agregarTipoBarco(String nombre, int tamanio) {
        tipoBarcos.add(new TipoBarco(nombre, tamanio));
    }

    public void agregarTipoTactica(String nombre) {
        tipoTacticas.add(new TipoTactica(nombre));
    }

    public Batalla crearBatalla(String nombre, TipoTactica tactica, int celdasH, int celdasV,
            List<Integer> cantidades) throws IngresoInvalidoException {
        boolean sinNombre = (nombre == null || nombre.isBlank());
        if (sinNombre) {
            do {
                nombre = Batalla.asignarNombre();
            } while (nombreRepetido(nombre));
        } else if (nombreRepetido(nombre)) {
            throw new IngresoInvalidoException(
                    "No se puede librar más de una batalla en el mismo lugar, cambie de nombre");
        }
        Batalla b = new Batalla(nombre, tactica, celdasH, celdasV, cantidades, tipoBarcos);
        batallas.add(b);
        Fachada.getInstancia().notificar(Fachada.Eventos.cambioListaBatallasSistema);
        return b;
    }

    // --------------------- Busqueda / chequeo -----------------------------------

    private boolean nombreRepetido(String nombre) {
        for (Batalla b : batallas) {
            if (b.tieneNombre(nombre))
                return true;
        }
        return false;
    }

    public Batalla buscarBatalla(String nombre) throws IngresoInvalidoException {
        for (Batalla b : batallas) {
            if (b.tieneNombre(nombre)) {
                return b;
            }
        }
        throw new IngresoInvalidoException("No existe la batalla " + nombre);
    }
}
