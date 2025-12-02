🤖 SentimentAPI - Backend
Este projeto implementa uma API REST simples utilizando Java 21 e Spring Boot para classificar o sentimento de um texto (positivo, negativo ou neutro) baseado em regras de palavras-chave.

⚙️ Tecnologias Utilizadas
Linguagem: Java 21

Framework: Spring Boot 3.x

Construção: Maven

API Padrão: RESTful

🔍 Explicação Detalhada do Código
O código utiliza dois loops for (loops for-each em Java) para iterar sobre listas de palavras predefinidas e verificar se o texto de entrada as contém.

1. Preparação
Antes dos loops, a variável textoMinusculo é utilizada. Isso garante que a comparação seja insensível a maiúsculas e minúsculas (por exemplo, "Ótimo" e "ótimo" contarão como a mesma palavra).

Java

String textoMinusculo = texto.toLowerCase();
As variáveis de contagem são inicializadas em zero:

Java

int contagemPositiva = 0;
int contagemNegativa = 0;
2. Primeiro Bloco: Contagem Positiva
Java

for (String palavra : positivos) {
    if (textoMinusculo.contains(palavra)) {
        contagemPositiva++;
    }
}
for (String palavra : positivos): Este loop itera sobre cada elemento (palavra) dentro do array positivos.

O array positivos contém palavras como "ótimo", "excelente", "bom", etc.

if (textoMinusculo.contains(palavra)): Dentro do loop, esta é a condição de verificação. O método .contains() verifica se a palavra positiva atual está presente em qualquer lugar da string textoMinusculo.

contagemPositiva++;: Se a palavra for encontrada, o contador contagemPositiva é incrementado em 1.

Resultado: Ao final deste bloco, contagemPositiva terá o número total de palavras positivas únicas (ou repetidas, se a mesma palavra for diferente nas listas, o que não é o caso aqui) que apareceram no comentário do usuário.

3. Segundo Bloco: Contagem Negativa
Java

for (String palavra : negativos) {
    if (textoMinusculo.contains(palavra)) {
        contagemNegativa++;
    }
}
O funcionamento é idêntico ao primeiro bloco, mas opera sobre o array negativos (que contém palavras como "ruim", "péssimo", "horrível", etc.).

Ele incrementa o contador contagemNegativa sempre que uma palavra negativa é encontrada no texto.

Resultado: Ao final deste bloco, contagemNegativa terá o número total de palavras negativas que apareceram no comentário.

4. A Classificação
Após a execução desses dois blocos, o código compara os valores de contagemPositiva e contagemNegativa para determinar a classificação final:

Se contagemPositiva > contagemNegativa, o sentimento é "Positivo".

Se contagemNegativa > contagemPositiva, o sentimento é "Negativo".

Se forem iguais ou ambas forem zero, o sentimento é "Neutro".

Este é um método eficaz, embora simples, para a classificação de sentimentos e atende ao requisito de usar um "modelo simples".

![sentimento1](https://github.com/user-attachments/assets/a527dd8d-0f1b-40e5-a2c0-a6ae318588b8)
