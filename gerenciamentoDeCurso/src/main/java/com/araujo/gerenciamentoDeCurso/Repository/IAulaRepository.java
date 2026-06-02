package com.araujo.gerenciamentoDeCurso.Repository;

import com.araujo.gerenciamentoDeCurso.Entity.AulaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IAulaRepository extends JpaRepository<AulaEntity, Long> {
}
