package com.metodochino.aprendiz_ingles.domain.service;

import com.metodochino.aprendiz_ingles.domain.ports.in.AprenderInglesUseCase;
import com.metodochino.aprendiz_ingles.domain.ports.out.IAOutputPort;
import com.metodochino.aprendiz_ingles.infrastructure.adapters.out.persistence.LearningInteraction;
import com.metodochino.aprendiz_ingles.infrastructure.adapters.out.persistence.LearningRepository;
import com.metodochino.aprendiz_ingles.infrastructure.adapters.out.rest.UserClient;
import com.metodochino.aprendiz_ingles.infrastructure.adapters.out.rest.UserDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class MetodoChinoService implements AprenderInglesUseCase {

    private final IAOutputPort iaPort;
    private final UserClient userClient;
    private final LearningRepository learningRepository;

    @Override
    public String procesarFrase(String frase, Long userId) {
        // 1. Obtener datos del usuario
        UserDTO user = userClient.getUserById(userId);

        // 2. RECUPERAR MEMORIA: Buscamos el último reto que le pusimos
        String ultimoRetoIA = learningRepository.findFirstByUserIdOrderByFechaDesc(userId)
                .map(LearningInteraction::getRespuestaIA)
                .orElse("No hay interacciones previas. Es el inicio de la conversación.");

        // 3. Construir prompt inyectando el contexto previo
        String promptInteractivo = construirPrompt(frase, user, ultimoRetoIA);

        // 4. Consultar a la IA
        String respuestaIA = iaPort.consultarIA(promptInteractivo);

        // 5. GUARDAR la nueva interacción
        LearningInteraction interaction = LearningInteraction.builder()
                .userId(userId)
                .fraseUsuario(frase)
                .respuestaIA(respuestaIA)
                .nivelActual(user.getEnglishLevel() != null ? user.getEnglishLevel() : "A1")
                .progresoAlcanzado(user.getLevelProgress())
                .fecha(LocalDateTime.now())
                .build();

        learningRepository.save(interaction);

        return respuestaIA;
    }

    private String construirPrompt(String frase, UserDTO user, String contextoPrevio) {
        String nivel = (user.getEnglishLevel() != null) ? user.getEnglishLevel() : "A1";

        return String.format(
                "### ROL: TUTOR LINGÜÍSTICO EXPERTO (MÉTODO CHINO) ###\n" +
                        "Alumno: %s | Nivel: %s | Progreso: %d%%\n\n" +

                        "### CONTEXTO DE LA CONVERSACIÓN (MEMORIA):\n" +
                        "Tu última respuesta y reto enviado fue: \"%s\"\n\n" +

                        "### MISIÓN ACTUAL:\n" +
                        "El alumno acaba de responder: \"%s\"\n" +
                        "Analiza si el alumno está cumpliendo el reto que le pusiste anteriormente o si es una frase nueva.\n\n" +

                        "### REGLAS DE ORO:\n" +
                        "1. **RECONOCIMIENTO**: Si el alumno cumplió el reto anterior, felicítalo efusivamente antes de la evaluación.\n" +
                        "2. **CERO CONTRADICCIONES**: Si corriges añadiendo 'to' o 'the', explica que son necesarios, nunca que se omiten.\n" +
                        "3. **FONÉTICA DE BARRIO**: (OBLIGATORIO) Escribe la pronunciación como se lee en español mexicano (ej: 'I want' -> 'ai uánt'). PROHIBIDO símbolos fonéticos raros.\n" +
                        "4. **CHUNKS**: Divide en bloques con significado (ej: 'to the cinema').\n\n" +

                        "### FORMATO DE RESPUESTA:\n" +
                        "**EVALUACIÓN**: (Resalta la frase correcta en negritas. Si cumplió el reto, menciónalo aquí).\n" +
                        "**CHUNKS**: Tabla con | Inglés | Traducción | Pronunciación (Español) |\n" +
                        "**ESTRUCTURA**: Explicación breve y clara de la gramática.\n" +
                        "**RETO INTERACTIVO**: Propón un nuevo ejercicio para continuar la práctica sin cortes.",
                user.getUsername(), nivel, user.getLevelProgress(), contextoPrevio, frase
        );
    }
}