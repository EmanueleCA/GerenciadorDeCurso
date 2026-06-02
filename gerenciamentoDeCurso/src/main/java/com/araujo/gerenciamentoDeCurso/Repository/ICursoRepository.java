package com.araujo.gerenciamentoDeCurso.Repository;

import com.araujo.gerenciamentoDeCurso.Entity.CursoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ICursoRepository extends JpaRepository<CursoEntity, Long> {
}
