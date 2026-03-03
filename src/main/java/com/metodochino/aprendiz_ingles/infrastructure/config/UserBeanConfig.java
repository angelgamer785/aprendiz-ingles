package com.metodochino.aprendiz_ingles.infrastructure.config;

import com.metodochino.aprendiz_ingles.domain.ports.out.IAOutputPort;
import com.metodochino.aprendiz_ingles.domain.service.MetodoChinoService;
import com.metodochino.aprendiz_ingles.infrastructure.adapters.out.rest.UserClient;
import com.metodochino.aprendiz_ingles.infrastructure.adapters.out.persistence.LearningRepository; // Asegúrate de importar esto
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UserBeanConfig {

    @Bean
    public MetodoChinoService metodoChinoService(
            IAOutputPort iaPort,
            UserClient userClient,
            LearningRepository learningRepository) { // 1. Añadimos el repo como parámetro

        // 2. Se lo pasamos al constructor (que ahora pide 3 argumentos)
        return new MetodoChinoService(iaPort, userClient, learningRepository);
    }
}