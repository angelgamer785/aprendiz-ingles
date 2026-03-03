package com.metodochino.aprendiz_ingles.infrastructure.adapters.out.externalapi;

import com.metodochino.aprendiz_ingles.domain.ports.out.IAOutputPort;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Component;

@Component
public class OllamaAdapter implements IAOutputPort {

    private final ChatClient chatClient;

    // Inyectamos el Builder que Spring AI configura automáticamente
    public OllamaAdapter(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    @Override
    public String consultarIA(String prompt) {
        try {
            // Llamada fluida a la IA
            return chatClient.prompt()
                    .user(prompt)
                    .call()
                    .content();
        } catch (Exception e) {
            return "Error al conectar con el motor de IA (Ollama): " + e.getMessage();
        }
    }
}