package com.metodochino.aprendiz_ingles.domain.ports.in;

/**
 * Puerto de entrada que define la operación principal
 * del microservicio de aprendizaje.
 */
public interface AprenderInglesUseCase {

    /**
     * Procesa una frase en inglés utilizando el Método Chino.
     * * @param fraseLa frase que el usuario quiere aprender/analizar.
     * @param userId El ID del usuario para validar su existencia y nivel (FREE/VIP).
     * @return La respuesta generada por la IA con el análisis por bloques.
     */
    String procesarFrase(String frase, Long userId);
}