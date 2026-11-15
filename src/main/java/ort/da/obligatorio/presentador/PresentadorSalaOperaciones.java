package ort.da.obligatorio.presentador;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpSession;
import ort.da.obligatorio.modelo.Batalla;
import ort.da.obligatorio.modelo.Fachada;
import ort.da.obligatorio.modelo.IngresoInvalidoException;
import ort.da.obligatorio.observador.Observable;
import ort.da.obligatorio.observador.Observador;

@RestController
@RequestMapping("/salaOperaciones")
public class PresentadorSalaOperaciones implements Observador {

    private Fachada fachada;

    public PresentadorSalaOperaciones(Fachada fachada) {
        this.fachada = fachada;
    }

    @PostMapping("/iniciarCU")
    public Commands iniciarCU() {
        // falta agregarlo como observador .agregarObservador(this);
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

    // COMANDOS

    private Command estadisticas() {
        EstadisticaDTO datosEstadistica = new EstadisticaDTO(fachada.batallasGanadas(), fachada.batallasPerdidas(),
                fachada.exitoDeCampania());
        return new Command("estadisticas", datosEstadistica);
    }

    private Command batallas() {
        return new Command("batallas", BatallaDTO.listaDTOs(fachada.getBatallas()));
    }

    @Override
    public void actualizar(Object evento, Observable origen) {
        // por implementar
    }

}
