package ort.da.obligatorio.presentador;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import ort.da.obligatorio.modelo.Batalla;

@RestController
@RequestMapping("/combate")
public class PresentadorCombate {

    private Batalla batallaActual;

}
