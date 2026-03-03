package com.metodochino.aprendiz_ingles.infrastructure.adapters.out.rest;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDTO {
    private Long id;
    private String username;
    private String tier;

    // Estos son los campos clave para tu nueva lógica interactiva
    private String englishLevel;
    private int levelProgress;
}