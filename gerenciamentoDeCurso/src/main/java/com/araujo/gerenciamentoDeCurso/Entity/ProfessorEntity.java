package com.araujo.gerenciamentoDeCurso.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "professor")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class ProfessorEntity {

    //Atributos
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String nome;
    @Column(nullable = false)
    private String especialidade;
    @Column(nullable = false, unique = true)
    private String email;

    //Relacionamentos
    @OneToMany(mappedBy = "professor")
    private List<CursoEntity> cursos;
}
