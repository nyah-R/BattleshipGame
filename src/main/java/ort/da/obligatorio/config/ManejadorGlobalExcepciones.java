package ort.da.obligatorio.config;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import ort.da.obligatorio.modelo.IngresoInvalidoException;

@RestControllerAdvice
public class ManejadorGlobalExcepciones {

    @ExceptionHandler(IngresoInvalidoException.class)
    public ResponseEntity<String> manejarException(IngresoInvalidoException ex) {

        return ResponseEntity.status(299).body(ex.getMessage());
    }
}
