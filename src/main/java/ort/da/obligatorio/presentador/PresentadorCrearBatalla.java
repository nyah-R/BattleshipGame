package ort.da.obligatorio.presentador;

import java.util.List;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpSession;
import ort.da.obligatorio.modelo.Batalla;
import ort.da.obligatorio.modelo.Fachada;
import ort.da.obligatorio.modelo.IngresoInvalidoException;
import ort.da.obligatorio.modelo.TipoTactica;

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
    public Commands crearBatalla(HttpSession sesionHttp, @RequestParam String nombre, @RequestParam int posTipoTactica,
            @RequestParam(defaultValue = "0") int cantFila, @RequestParam(defaultValue = "0") int cantCol,
            @RequestParam List<Integer> cantBarcos) throws IngresoInvalidoException {
        TipoTactica tipoTactica = null;
        if (posTipoTactica >= 0) {
            tipoTactica = fachada.getTipoTacticas().get(posTipoTactica);
        }
        Batalla b = fachada.crearBatalla(nombre, tipoTactica, cantCol, cantFila, cantBarcos);
        sesionHttp.setAttribute("batalla", b);
        return Commands.create(batallaExitosa("/desplegarFlota.html"));
    }

    // COMANDOS

    private Command batallaExitosa(String urlDestino) {
        return new Command("batallaExitosa", urlDestino);
    }

    private Command tiposTacticas() {
        return new Command("tiposTacticas", TipoTacticaDTO.listaDTOs(fachada.getTipoTacticas()));
    }

    private Command tiposBarcos() {
        return new Command("tiposBarcos", TipoBarcoDTO.listaDTOs(fachada.getTipoBarcos()));
    }
}
