package com.araujo.gerenciamentoDeCurso.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import jakarta.validation.constraints.NotNull;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class AulaDto {

    private Long id;
    @NotNull
    private String descricao;
    @NotNull
    private Long cursoId;
    @NotNull
    private Integer ordem;
}
