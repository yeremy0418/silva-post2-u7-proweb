package com.universidad.apiproductos.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

/**
 * Manejador global de excepciones.
 * Intercepta RuntimeException lanzadas en cualquier controlador
 * y devuelve una respuesta JSON estructurada en lugar del HTML
 * de error por defecto de Spring Boot.
 *
 * Ejemplo: GET /api/productos/999
 *   → 404 Not Found
 *   → { "error": "Producto no encontrado: 999" }
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Map<String, String>> handleRuntime(RuntimeException ex) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", ex.getMessage()));
    }
}
