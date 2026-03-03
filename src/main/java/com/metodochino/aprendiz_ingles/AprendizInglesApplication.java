package com.metodochino.aprendiz_ingles;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients; // <--- IMPORTANTE

@SpringBootApplication
@EnableFeignClients // <--- ESTA ES LA LLAVE QUE FALTA
public class AprendizInglesApplication {
	public static void main(String[] args) {
		SpringApplication.run(AprendizInglesApplication.class, args);
	}
}