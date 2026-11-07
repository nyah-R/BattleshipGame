package ort.da.obligatorio.presentador;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import ort.da.obligatorio.modelo.Fachada;

@RestController
@RequestMapping("/salaOperaciones")
public class PresentadorSalaOperaciones {

    private Fachada fachada;

    public PresentadorSalaOperaciones(Fachada fachada) {
        this.fachada = fachada;
    }

    @PostMapping("iniciarCU")
    public Commands iniciarCU() {
       // return Commands.create(fachada.)
        return null;
    }

}
