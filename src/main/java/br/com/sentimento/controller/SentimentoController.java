package br.com.sentimento.controller;

import br.com.sentimento.entity.Sentimento;
import br.com.sentimento.service.SentimentoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/sentimento")
@CrossOrigin(origins = "*")
public class SentimentoController {

    @Autowired
    private SentimentoService sentimentoService;

    // Endpoint para classificar o sentimento
    @PostMapping // Mapeia requisições POST
    public Sentimento classificar(@RequestBody String texto) {

        // 1. Logica de Classificacao
        String resultado = sentimentoService.classificarSentimento(texto);

        // 2. Retorna a resposta padronizada
        return new Sentimento(texto, resultado);
    }
}
