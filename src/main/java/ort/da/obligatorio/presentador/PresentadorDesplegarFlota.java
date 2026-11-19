package ort.da.obligatorio.presentador;

import java.util.List;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.SessionAttribute;
import org.springframework.web.context.annotation.SessionScope;

import ort.da.obligatorio.modelo.Barco;
import ort.da.obligatorio.modelo.Batalla;
import ort.da.obligatorio.modelo.IngresoInvalidoException;
import ort.da.obligatorio.modelo.Orientacion;
import ort.da.obligatorio.modelo.SituacionCelda;
import ort.da.obligatorio.observador.Observable;
import ort.da.obligatorio.observador.Observador;

@RestController
@SessionScope
@RequestMapping("/desplegarFlota")
public class PresentadorDesplegarFlota implements Observador {

    private Batalla batalla;
    private ConexionNavegador conexionNavegador;
    private Orientacion orientacion = Orientacion.HORIZONTAL;

    public PresentadorDesplegarFlota(ConexionNavegador conexionNavegador) {
        this.conexionNavegador = conexionNavegador;
    }

    @PostMapping("/inicializarVista")
    public Commands inicializarVista(@SessionAttribute(name = "batalla", required = false) Batalla batalla) {
        if (batalla == null) {
            return Commands.create(new Command("volver", "/"));
        }
        this.batalla = batalla;
        this.orientacion = Orientacion.HORIZONTAL;
        batalla.agregarObservador(this);
        return Commands.create(inicializar(), lugar(), barcos(), celdasPropias(), leyenda());
    }

    @PostMapping("/librarBatalla")
    public Commands librarBatalla() throws IngresoInvalidoException {
        batalla.librarBatalla();
        return Commands.create(librar());
    }

    @PostMapping("/orientacion")
    public Commands cambiarOrientacion(int orientacion) {
        if (orientacion == 0) {
            this.orientacion = Orientacion.HORIZONTAL;
        } else {
            this.orientacion = Orientacion.VERTICAL;
        }
        return Commands.create(leyenda());
    }

    @PostMapping("/clickEnAguasPropias")
    public Commands ubicarBarco(int coordenadaVertical, int coordenadaHorizontal)
            throws IngresoInvalidoException {
        batalla.ubicarBarco(coordenadaVertical, coordenadaHorizontal, orientacion);
        return Commands.create(celdasPropias(), barcos(), leyenda());

    }

    @PostMapping("/clickEnAguasEnemigas")
    public Commands clickEnAguasEnemigas() {
        return Commands.create(mensaje("No puede ubicar barcos en aguas enemigas"));
    }

    @PostMapping("/finalizarCU")
    public void finalizarCU() {
        if (batalla != null) {
            batalla.quitarObservador(this);

        }
    }

    // COMANDOS

    private Command lugar() {
        return new Command("lugar", batalla.getNombreBatalla());
    }

    private Command barcos() {
        return new Command("barcosDisponibles",
                BarcoDTO.listaDTOs(batalla.getJugadorHumano().getFlota().getBarcosSinUbicar()));
    }

    private Command librar() {
        return new Command("batallaLibrada", null);
    }


    private Command celdasPropias() {
        return new Command("celdasPropias", CeldaDTO.listaDTOs(batalla.celdasAguasPropias()));
    }

    private Command inicializar() {
        return new Command("inicializar", new InicializarDto(
                batalla.getJugadorHumano().getOceano().getCantCeldasV(),
                batalla.getJugadorHumano().getOceano().getCantCeldasH(),
                "/desplegarFlota/clickEnAguasPropias",
                "/desplegarFlota/clickEnAguasEnemigas"));
    }

    private Command leyenda() {
        String texto = "Batalla preparada";
        List<Barco> sinUbicar = batalla.getJugadorHumano().getFlota().getBarcosSinUbicar();
        if (!sinUbicar.isEmpty()) {
            texto = "Posicione su " + sinUbicar.get(0).getNombre().toLowerCase()
                    + " en forma " + orientacion.name().toLowerCase();
        }
        return new Command("leyenda", texto);
    }

    private Command mensaje(String texto) {
        return new Command("mostrarMensaje", texto);
    }

    // OBSERVADOR

    @Override
    public void actualizar(Object evento, Observable origen) {
        if (evento.equals(Batalla.Eventos.cambioFlota)) {
            conexionNavegador.enviarJSON(Commands.create(celdasPropias(), barcos(), leyenda()));
        }
        if (evento.equals(Batalla.Eventos.cambioEstado)) {
            conexionNavegador.enviarJSON(Commands.create(librar()));
        }
    }

}
