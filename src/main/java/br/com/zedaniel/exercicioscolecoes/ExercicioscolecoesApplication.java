package br.com.zedaniel.exercicioscolecoes;

import br.com.zedaniel.exercicioscolecoes.principal.Principal;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ExercicioscolecoesApplication implements CommandLineRunner {

	public static void main(String[] args) {

		SpringApplication.run(ExercicioscolecoesApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Principal principal = new Principal();
		principal.exibeExercicios();
	}
}
