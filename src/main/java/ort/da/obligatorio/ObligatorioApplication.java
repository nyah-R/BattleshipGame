package ort.da.obligatorio;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import ort.da.obligatorio.modelo.IngresoInvalidoException;
import ort.da.obligatorio.modelo.Precarga;

@SpringBootApplication
public class ObligatorioApplication {

	public static void main(String[] args) throws IngresoInvalidoException {
		Precarga.cargar();
		SpringApplication.run(ObligatorioApplication.class, args);

	}

}
