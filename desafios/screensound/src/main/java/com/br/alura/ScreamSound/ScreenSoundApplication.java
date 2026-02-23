package com.br.alura.ScreamSound;

import com.br.alura.ScreamSound.principal.Principal;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ScreenSoundApplication implements CommandLineRunner {

    private Principal principal;

    public ScreenSoundApplication(Principal principal) {
        this.principal = principal;
    }


	public static void main(String[] args) {
		SpringApplication.run(ScreenSoundApplication.class, args);
	}

    @Override
    public void run(String... args) {
        principal.exibirMenu();
    }
}
