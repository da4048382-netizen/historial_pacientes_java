package com.pacientes.historial;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {"com.pacientes.historial", "pacientes.historial"})
public class HistorialApplication {

	public static void main(String[] args) {
		SpringApplication.run(HistorialApplication.class, args);
	}

}
