package com.araujo.gerenciamentoDeCurso.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "curso")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class CursoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String nome;

    //Relacionamentos
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "professor_id")
    private ProfessorEntity professor;

    @OneToMany(mappedBy = "curso", cascade = CascadeType.ALL)
    private List<AulaEntity> aulas = new ArrayList<>();

    @OneToMany(mappedBy = "curso")
    private List<MatriculaEntity> matriculas;
}
