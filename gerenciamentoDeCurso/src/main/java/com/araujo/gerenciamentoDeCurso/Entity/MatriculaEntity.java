package com.araujo.gerenciamentoDeCurso.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "matricula")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class MatriculaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "data_matricula", nullable = false)
    private LocalDate dataMatricula;
    @Column(nullable = false)
    private String status;

    //Relacionamentos
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "aluno_id")
    private AlunoEntity aluno;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "curso_id")
    private CursoEntity curso;
}
