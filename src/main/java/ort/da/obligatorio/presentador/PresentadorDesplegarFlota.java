package ort.da.obligatorio.presentador;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import ort.da.obligatorio.modelo.Batalla;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/desplegarFlota")
public class PresentadorDesplegarFlota {

    private Batalla batallaProceso;

    @PostMapping("/inicializarVista")
    public Commands inicializarVista() {
        Command inicializar = new Command("inicializar",
                new InicializarDto(9, 12, "/clickEnAguasPropias", "/clickEnAguasEnemigas"));
        return Commands.create(inicializar);
    }

    @PostMapping("/librarBatalla")
    public Commands librarBatalla() {
        return null;

    }



}
