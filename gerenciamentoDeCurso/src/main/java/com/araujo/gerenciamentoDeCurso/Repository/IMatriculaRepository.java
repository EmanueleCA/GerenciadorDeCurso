package com.araujo.gerenciamentoDeCurso.Repository;

import com.araujo.gerenciamentoDeCurso.Entity.MatriculaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IMatriculaRepository extends JpaRepository<MatriculaEntity, Long> {
}
