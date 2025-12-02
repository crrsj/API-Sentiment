package br.com.sentimento.service;

import org.springframework.stereotype.Service;

@Service
public class SentimentoService {

    /**
     * Realiza uma classificação de sentimento simples baseada em palavras-chave.
     * @param texto comentário a ser analisado.
     * @return A classificação: "Positivo", "Negativo" ou "Neutro".
     */
    public String classificarSentimento(String texto) {
        if (texto == null || texto.trim().isEmpty()) {
            return "Neutro";
        }

        // Converte para minúsculas para facilitar a comparação
        String textoMinusculo = texto.toLowerCase();

        // --- Palavras Chave ---

        // Exemplo de Palavras Positivas
        String[] positivos = {"otimo", "excelente", "bom", "incrível", "maravilhoso", "perfeito", "adorei", "feliz"};

        // Exemplo de Palavras Negativas
        String[] negativos = {"ruim", "péssimo", "horrível", "lento", "decepcionante", "nunca mais", "terrível", "odeio"};

        int contagemPositiva = 0;
        int contagemNegativa = 0;

        // Contagem
        for (String palavra : positivos) {
            if (textoMinusculo.contains(palavra)) {
                contagemPositiva++;
            }
        }

        for (String palavra : negativos) {
            if (textoMinusculo.contains(palavra)) {
                contagemNegativa++;
            }
        }

        // Classificação
        if (contagemPositiva > contagemNegativa) {
            return "Positivo";
        } else if (contagemNegativa > contagemPositiva) {
            return "Negativo";
        } else {
            return "Neutro";
        }
    }
}
