package com.example.demo.controller;

import org.springframework.web.bind.annotation.RestController;
import com.example.demo.service.PrestamoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import com.example.demo.dto.PrestamoValidatorDTO;

@RestController
public class PrestamoController {

    private final PrestamoService prestamoService;

    public PrestamoController(PrestamoService prestamoService) {
        this.prestamoService = prestamoService;
    }

    @PostMapping("/api/prestamos/validar")
    public ResponseEntity<Void> validar(@RequestBody PrestamoValidatorDTO body) {
        prestamoService.validar(body);
        return ResponseEntity.ok().build();
    }
}
