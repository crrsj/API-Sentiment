package br.com.sentimento;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@OpenAPIDefinition(
		info = @Info(
				title = "API - Analisador de Sentimentos",
				version = "1.0",
				description = "API para análise de sentimentos",
				contact = @Contact(name = "Carlos Roberto", email = "crrsj1@gmail.com")
		)
)
public class SentimentoApplication {

	public static void main(String[] args) {
		SpringApplication.run(SentimentoApplication.class, args);
	}

}
