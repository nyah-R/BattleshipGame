package ort.da.obligatorio.presentador;

import java.util.List;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.annotation.SessionScope;

import ort.da.obligatorio.modelo.Batalla;
import ort.da.obligatorio.modelo.Fachada;
import ort.da.obligatorio.modelo.IngresoInvalidoException;
import ort.da.obligatorio.modelo.TipoTactica;

@SessionScope
@RestController
@RequestMapping("/nuevaBatalla")
public class PresentadorCrearBatalla {

    private Fachada fachada;

    public PresentadorCrearBatalla(Fachada fachada) {
        this.fachada = fachada;
    }

    @PostMapping("/iniciarCU")
    public Commands iniciarCU() {
        return Commands.create(tiposTacticas(), tiposBarcos());
    }

    @PostMapping("/crearBatalla")
    public Commands crearBatalla(@RequestParam String nombre, @RequestParam int posTipoTactica,
            @RequestParam int cantFila, @RequestParam int cantCol,
            @RequestParam List<Integer> cantBarcos) throws IngresoInvalidoException {
        TipoTactica tipoTactica = null;
        if (posTipoTactica >= 0) {
            tipoTactica = fachada.getTipoTacticas().get(posTipoTactica);
        }
        Batalla b = fachada.crearBatalla(nombre, tipoTactica, cantCol, cantFila, cantBarcos);
        return Commands.create(batallaExitosa(b.getNombreBatalla()));

    }

    // COMANDOS

    // El presentador es independiente de la vista, no deberia conocerlas. Por eso
    // solo mando el comando vacio, la vista es quien sabe a cual otra ir
    private Command batallaExitosa(String nombreBatalla) {
        return new Command("batallaExitosa", nombreBatalla);
    }

    private Command tiposTacticas() {
        return new Command("tiposTacticas", TipoTacticaDTO.listaDTOs(fachada.getTipoTacticas()));
    }

    private Command tiposBarcos() {
        return new Command("tiposBarcos", TipoBarcoDTO.listaDTOs(fachada.getTipoBarcos()));
    }

    private Command mensaje(String texto) {
        return new Command("mensaje", texto);
    }
}
