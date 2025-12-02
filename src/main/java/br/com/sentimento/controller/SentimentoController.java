package br.com.sentimento.controller;

import br.com.sentimento.entity.Sentimento;
import br.com.sentimento.service.SentimentoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/sentimento")
@CrossOrigin(origins = "*")
public class SentimentoController {

    @Autowired
    private SentimentoService sentimentoService;


    @PostMapping
    @Operation(summary = "endpoint responsável pela classificação de sentimentos.")
    @ApiResponse(responseCode = "201", description = " success", content = {
            @Content(mediaType = "application.json", schema = @Schema(implementation = ResponseEntity.class))
    })
    public Sentimento classificar(@RequestBody String texto) {

        // 1. Logica de Classificacao
        String resultado = sentimentoService.classificarSentimento(texto);

        // 2. Retorna a resposta padronizada
        return new Sentimento(texto, resultado);
    }
}
