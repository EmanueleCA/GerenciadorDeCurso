package com.araujo.gerenciamentoDeCurso.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class CursoDto {

    private Long id;
    @NotBlank
    private String nome;
    @NotNull
    private Long professorId;

}
