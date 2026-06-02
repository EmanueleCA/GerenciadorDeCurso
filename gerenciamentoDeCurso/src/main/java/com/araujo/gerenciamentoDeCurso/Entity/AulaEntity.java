package com.araujo.gerenciamentoDeCurso.Entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "aula")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class AulaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String descricao;
    @Column(nullable = false)
    private Integer ordem;

    //Relacionamentos
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "curso_id")
    private CursoEntity curso;
}
