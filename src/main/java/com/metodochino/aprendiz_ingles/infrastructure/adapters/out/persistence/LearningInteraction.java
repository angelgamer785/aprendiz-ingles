package com.metodochino.aprendiz_ingles.infrastructure.adapters.out.persistence;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "learning_interactions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LearningInteraction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Relacionamos con el ID del usuario del otro microservicio
    private Long userId;

    @Column(columnDefinition = "TEXT")
    private String fraseUsuario;

    @Column(columnDefinition = "TEXT")
    private String respuestaIA;

    private String nivelActual; // Ejemplo: "A1"
    private int progresoAlcanzado; // Ejemplo: 35

    private LocalDateTime fecha;

    @PrePersist
    protected void onCreate() {
        this.fecha = LocalDateTime.now();
    }
}