package ort.da.obligatorio.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import ort.da.obligatorio.modelo.Fachada;

@Configuration
public class ConfigAppBatallaNaval {

    @Bean
    public Fachada fachada() {
        return Fachada.getInstancia();
    }
}
