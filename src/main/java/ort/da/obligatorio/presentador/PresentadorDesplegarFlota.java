package ort.da.obligatorio.presentador;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import ort.da.obligatorio.modelo.Batalla;
import ort.da.obligatorio.observador.Observable;
import ort.da.obligatorio.observador.Observador;

@RestController
@RequestMapping("/desplegarFlota")
public class PresentadorDesplegarFlota implements Observador {

    private Batalla batallaProceso;

    @PostMapping("/inicializarVista")
    public Commands inicializarVista() {
        // falta agregarlo como observador .agregarObservador(this);
        Command inicializar = new Command("inicializar",
                new InicializarDto(9, 12, "/clickEnAguasPropias", "/clickEnAguasEnemigas"));
        return Commands.create(inicializar);
    }

    @PostMapping("/librarBatalla")
    public Commands librarBatalla() {
        return null;

    }

    @Override
    public void actualizar(Object evento, Observable origen) {
        // por implementar
    }

}
