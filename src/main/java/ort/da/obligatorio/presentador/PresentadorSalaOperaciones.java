package ort.da.obligatorio.presentador;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import ort.da.obligatorio.modelo.Fachada;

@RestController
@RequestMapping("/salaOperaciones")
public class PresentadorSalaOperaciones {

    private Fachada fachada;

    public PresentadorSalaOperaciones(Fachada fachada) {
        this.fachada = fachada;
    }

    @PostMapping("/iniciarCU")
    public Commands iniciarCU() {
        return Commands.create(estadisticas(), batallas());
    }

    @PostMapping("/entrar")
    public Commands entrarBatalla(@RequestParam String nombre) {
        // dependiendo el estado de la batalla, voy a preparacion o al combate
        return null;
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

}
