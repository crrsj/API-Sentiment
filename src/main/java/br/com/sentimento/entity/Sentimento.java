package br.com.sentimento.entity;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Sentimento {

    private String textoOriginal;
    private String classificacao;
}
