package com.seuprojeto.auth.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class SecureController {

    @GetMapping("/seguro")
    public ResponseEntity<Map<String, String>> endpointSeguro(Authentication authentication) {
        return ResponseEntity.ok(
                Map.of(
                        "mensagem", "Você acessou um endpoint protegido",
                        "usuario", authentication.getName()
                )
        );
    }
}
