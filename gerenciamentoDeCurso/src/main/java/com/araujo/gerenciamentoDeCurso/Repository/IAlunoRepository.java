package com.araujo.gerenciamentoDeCurso.Repository;

import com.araujo.gerenciamentoDeCurso.Entity.AlunoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface IAlunoRepository extends JpaRepository<AlunoEntity, Long> {

    //@Override
    //Optional<AlunoEntity> findById(Long aLong);
}
