package ort.da.obligatorio.presentador;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import ort.da.obligatorio.modelo.Fachada;

@RestController
@RequestMapping("/nuevaBatalla")
public class PresentadorCrearBatalla {

    private Fachada fachada;

    public PresentadorCrearBatalla(Fachada fachada) {
        this.fachada = fachada;
    }

    @PostMapping("/inicioCU")
    public Commands inicioCU() {
        return Commands.create(tiposTacticas(), tipoBarcos());
    }

    // COMANDOS

    private Command tiposTacticas() {
        return new Command("tiposTacticas", TipoTacticaDTO.listaDTOs(fachada.getTipoTacticas()));
    }

    private Command tipoBarcos() {
        return new Command("tiposBarcos", TipoBarcoDTO.listaDTOs(fachada.getTipoBarcos()));
    }

}
