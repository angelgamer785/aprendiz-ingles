package com.metodochino.aprendiz_ingles.infrastructure.adapters.in.web;

import com.metodochino.aprendiz_ingles.domain.ports.in.AprenderInglesUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/aprender") // Cambiado para coincidir con tu Postman
@RequiredArgsConstructor
public class InglesController {

    private final AprenderInglesUseCase aprenderInglesUseCase;

    @PostMapping("/procesar") // Cambiado a POST y ruta /procesar
    public ResponseEntity<String> aprender(
            @RequestBody String frase, // Ahora la frase se lee del Body
            @RequestParam Long userId) {

        String respuestaIA = aprenderInglesUseCase.procesarFrase(frase, userId);
        return ResponseEntity.ok(respuestaIA);
    }
}