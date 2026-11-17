package ort.da.obligatorio.presentador;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.annotation.SessionScope;

import jakarta.servlet.http.HttpSession;
import ort.da.obligatorio.modelo.Batalla;
import ort.da.obligatorio.modelo.Fachada;
import ort.da.obligatorio.modelo.IngresoInvalidoException;
import ort.da.obligatorio.observador.Observable;
import ort.da.obligatorio.observador.Observador;

@RestController
@SessionScope
@RequestMapping("/salaOperaciones")
public class PresentadorSalaOperaciones implements Observador {

    private Fachada fachada;
    private ConexionNavegador conexionNavegador;

    public PresentadorSalaOperaciones(Fachada fachada, ConexionNavegador conexionNavegador) {
        this.fachada = fachada;
        this.conexionNavegador = conexionNavegador;
    }

    @PostMapping("/iniciarCU")
    public Commands iniciarCU() {
        fachada.agregarObservador(this);
        return Commands.create(estadisticas(), batallas());
    }

    @PostMapping("/entrar")
    public Commands entrarBatalla(HttpSession sesionHttp, @RequestParam String nombre)
            throws IngresoInvalidoException {
        Batalla b = fachada.buscarBatalla(nombre);
        sesionHttp.setAttribute("batalla", b);
        if (b.estaEnPreparacion()) {
            return Commands.create(new Command("entrarPreparacion", ""));
        }
        return Commands.create(new Command("entrarCombate", ""));
    }

    @PostMapping("/finalizarCU")
    public void finalizarCU() {
        fachada.quitarObservador(this);
    }

    // COMANDOS

    private Command estadisticas() {
        EstadisticaDTO datosEstadistica = new EstadisticaDTO(fachada.batallasGanadas(), fachada.batallasPerdidas(),
                fachada.exitoDeCampania());
        return new Command("estadisticas", datosEstadistica);
    }

    private Command batallas() {
        return new Command("batallas", BatallaDTO.listaDTOs(fachada.getBatallas()));
    }

    // OBSERVADOR

    @Override
    public void actualizar(Object evento, Observable origen) {
        if (evento.equals(Fachada.Eventos.cambioListaBatallasSistema)) {
            conexionNavegador.enviarJSON(Commands.create(batallas(), estadisticas()));
        }
    }

}
