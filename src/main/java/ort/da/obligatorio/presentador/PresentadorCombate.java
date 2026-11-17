package ort.da.obligatorio.presentador;

import java.util.List;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.SessionAttribute;
import org.springframework.web.context.annotation.SessionScope;

import ort.da.obligatorio.modelo.Barco;
import ort.da.obligatorio.modelo.Batalla;
import ort.da.obligatorio.modelo.Celda;
import ort.da.obligatorio.modelo.IngresoInvalidoException;
import ort.da.obligatorio.modelo.SituacionCelda;
import ort.da.obligatorio.observador.Observable;
import ort.da.obligatorio.observador.Observador;

@RestController
@SessionScope
@RequestMapping("/combate")
public class PresentadorCombate implements Observador {

   private Batalla batalla;
   private ConexionNavegador conexionNavegador;

   public PresentadorCombate(ConexionNavegador conexionNavegador) {
      this.conexionNavegador = conexionNavegador;
   }

   @PostMapping("/inicializarVista")
   public Commands inicializarVista(@SessionAttribute(name = "batalla", required = false) Batalla batalla) {
      if (batalla == null) {
         return Commands.create(new Command("volver", "/"));
      }
      this.batalla = batalla;
      batalla.agregarObservador(this);
      return agregarTableros(Commands.create(inicializar(), nombre()));
   }

   @PostMapping("/clickEnAguasPropias")
   public Commands clickEnAguasPropias() {
      return Commands.create(mensaje("No puede disparar a sus propias aguas"));
   }

   @PostMapping("/clickEnAguasEnemigas")
   public Commands disparar(int coordenadaVertical, int coordenadaHorizontal)
         throws IngresoInvalidoException {
      batalla.disparar(coordenadaVertical, coordenadaHorizontal);
      return agregarTableros(Commands.create());
   }

   @PostMapping("/finalizarCU")
   public void finalizarCU() {
      batalla.quitarObservador(this);
   }

   // COMANDOS

   private Command inicializar() {
      return new Command("inicializar", new InicializarDto(
            batalla.getJugadorHumano().getOceano().getCantCeldasV(),
            batalla.getJugadorHumano().getOceano().getCantCeldasH(),
            "/combate/clickEnAguasPropias",
            "/combate/clickEnAguasEnemigas"));
   }

   private Command bajas() {
      String texto = "";
      for (Barco b : batalla.getJugadorMaquina().getFlota().getBarcosHundidos()) {
         texto += "{" + b.getTamanio() + "} ";
      }
      return new Command("bajasEnemigas", texto.trim());
   }

   private Command ronda() {
      return new Command("ronda", batalla.getNumeroRonda());
   }

   private Command estado() {
      return new Command("estado", batalla.getNombreEstado());
   }

   private Command nombre() {
      return new Command("nombre", batalla.getNombreBatalla());
   }

   private void agregarCeldas(Commands cmds, String comando, List<Celda> celdas, String valor) {
      for (Celda c : celdas) {
         cmds.add(new Command(comando,
               new ValorDto(c.getFila(), c.getColumna(), valor)));
      }
   }

   private Commands agregarTableros(Commands cmds) {
      cmds.add(bajas(), ronda(), estado());
      agregarCeldas(cmds, "mostrarAguasPropias",
            batalla.getJugadorHumano().getOceano().getCeldas(SituacionCelda.BARCO_SANO), "barco");
      agregarCeldas(cmds, "mostrarAguasPropias",
            batalla.getJugadorHumano().getOceano().getCeldas(SituacionCelda.IMPACTO), "impacto");
      agregarCeldas(cmds, "mostrarAguasPropias", batalla.getJugadorHumano().getOceano().getCeldas(SituacionCelda.AGUA),
            "agua");
      agregarCeldas(cmds, "mostrarAguasEnemigas",
            batalla.getJugadorMaquina().getOceano().getCeldas(SituacionCelda.IMPACTO), "impacto");
      agregarCeldas(cmds, "mostrarAguasEnemigas",
            batalla.getJugadorMaquina().getOceano().getCeldas(SituacionCelda.AGUA), "agua");
      if (batalla.esPerdida()) {
         agregarCeldas(cmds, "mostrarAguasEnemigas",
               batalla.getJugadorMaquina().getOceano().getCeldas(SituacionCelda.BARCO_SANO), "barco");
      }
      return cmds;
   }

   private Command mensaje(String texto) {
      return new Command("mostrarMensaje", texto);
   }

   // OBSERVADOR

   @Override
   public void actualizar(Object evento, Observable origen) {
      if (evento.equals(Batalla.Eventos.disparoRealizado) || evento.equals(Batalla.Eventos.cambioEstado)) {
         conexionNavegador.enviarJSON(agregarTableros(Commands.create()));
      }
   }

}
