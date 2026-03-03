package com.metodochino.aprendiz_ingles.domain.ports.out;

/**
 * Puerto de salida para la comunicación con el motor de IA.
 * Sigue el principio de inversión de dependencia.
 */
public interface IAOutputPort {

    /**
     * Envía un prompt procesado a la IA y retorna su respuesta.
     * * @param prompt El texto ya formateado con las reglas del Método Chino.
     * @return La respuesta textual de la IA (análisis de bloques, traducción, etc).
     */
    String consultarIA(String prompt);
}