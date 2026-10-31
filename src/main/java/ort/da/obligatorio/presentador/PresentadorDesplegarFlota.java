package ort.da.obligatorio.presentador;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import ort.da.obligatorio.modelo.Batalla;

@RestController
@RequestMapping("/flota")
public class PresentadorDesplegarFlota {

    private Batalla batallaProceso;

}
