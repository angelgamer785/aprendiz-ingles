package com.metodochino.aprendiz_ingles.infrastructure.adapters.out.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface LearningRepository extends JpaRepository<LearningInteraction, Long> {
    List<LearningInteraction> findByUserId(Long userId);

    // Este método es clave: busca la última interacción para darle memoria a la IA
    Optional<LearningInteraction> findFirstByUserIdOrderByFechaDesc(Long userId);
}