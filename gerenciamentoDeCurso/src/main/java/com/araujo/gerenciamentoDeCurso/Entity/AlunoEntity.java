package com.araujo.gerenciamentoDeCurso.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "aluno")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class AlunoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String nome;
    @Column(nullable = false, unique = true)
    private String email;
    @Column(name = "data_nascimento", nullable = false)
    private LocalDate dataNascimento;

    //Relacionamentos
    @OneToMany(mappedBy = "aluno")
    private List<MatriculaEntity> matriculas;

}
