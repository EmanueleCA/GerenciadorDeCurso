package com.araujo.gerenciamentoDeCurso.Repository;

import com.araujo.gerenciamentoDeCurso.Entity.ProfessorEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface IProfessorRepository extends JpaRepository<ProfessorEntity, Long> {

    Optional<ProfessorEntity> findByEmail(String email);
}
