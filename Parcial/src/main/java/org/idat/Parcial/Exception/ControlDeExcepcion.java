package org.idat.Parcial.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import com.fasterxml.jackson.databind.exc.InvalidFormatException;

import java.time.LocalTime;
import java.util.*;

@ControllerAdvice
public class ControlDeExcepcion {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> manejarValidaciones(MethodArgumentNotValidException ex) {
        List<String> errores = new ArrayList<>();
        ex.getBindingResult().getFieldErrors().forEach(error ->
                errores.add(error.getField().toUpperCase() + ": " + error.getDefaultMessage()));

        Map<String, Object> respuesta = new LinkedHashMap<>();
        respuesta.put("error", true);
        respuesta.put("tipoError", "ERROR_DE_VALIDACION");
        respuesta.put("detalles", errores);
        respuesta.put("hora", LocalTime.now().toString());

        return new ResponseEntity<>(respuesta, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(InvalidFormatException.class)
    public ResponseEntity<Map<String, Object>> manejarFormatoInvalido(InvalidFormatException ex) {
        Map<String, Object> respuesta = new LinkedHashMap<>();
        respuesta.put("error", true);
        respuesta.put("tipoError", "ERROR_DE_FORMATO");

        if (ex.getTargetType() != null && ex.getTargetType().getSimpleName().equals("EstadoSolicitud")) {
            respuesta.put("detalles", List.of("ESTADO: EL ESTADO DEBE SER UNO DE: PENDIENTE, EN_PROCESO, COMPLETADO, CANCELADO"));
            respuesta.put("valorRecibido", ex.getValue());
            respuesta.put("valoresPermitidos", List.of("PENDIENTE", "EN_PROCESO", "COMPLETADO", "CANCELADO"));
        } else {
            respuesta.put("detalles", List.of("FORMATO_DE_DATO_INVALIDO: " + ex.getOriginalMessage()));
        }

        respuesta.put("hora", LocalTime.now().toString());
        return new ResponseEntity<>(respuesta, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Map<String, Object>> manejarRuntime(RuntimeException ex) {
        Map<String, Object> respuesta = new LinkedHashMap<>();
        respuesta.put("error", true);
        respuesta.put("tipoError", "ERROR_INTERNO");
        respuesta.put("detalles", List.of(ex.getMessage()));
        respuesta.put("hora", LocalTime.now().toString());
        return new ResponseEntity<>(respuesta, HttpStatus.BAD_REQUEST);
    }
}