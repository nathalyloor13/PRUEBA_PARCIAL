package com.edusmart.backend.controller;

import com.edusmart.backend.service.EduSmartAIService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/edusmart")
public class MarketingController {

    @Autowired
    private EduSmartAIService aiService;

    // Endpoint GET que recibe parámetros de la URL (?tema=X&audiencia=Y)
    // Retorna únicamente un String (texto plano), sin usar JSON.
    @GetMapping("/publicidad")
    public String obtenerPublicidad(
            @RequestParam("tema") String tema,
            @RequestParam("audiencia") String audiencia) {

        return aiService.generarPublicidad(tema, audiencia);
    }
}