package ort.da.obligatorio.presentador;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/combate")
public class PresentadorCombate {

   // private Batalla batallaActual;

   // sale del video de aulas
   @PostMapping("/inicializarVista")
   public Commands inicializarVista() {
      Command inicializar = new Command("inicializar",
            new InicializarDto(9, 12, "/clickEnAguasPropias", "/clickEnAguasEnemigas"));
      return Commands.create(inicializar);
   }

   @PostMapping("/clickEnAguasPropias")
   public Commands ubicarBarco(int coordenadaVertical, int coordenadaHorizontal) {
      Command barco = new Command(
            "mostrarAguasPropias",
            new ValorDto(coordenadaVertical, coordenadaHorizontal, "barco"));
      return Commands.create(barco);
   }

   @PostMapping("/clickEnAguasEnemigas")
   public Commands disparar(int coordenadaVertical, int coordenadaHorizontal) {
      Command disparo = new Command(
            "mostrarAguasEnemigas",
            new ValorDto(coordenadaVertical, coordenadaHorizontal, "agua"));
      return Commands.create(disparo);
   }
}
