package com.araujo.gerenciamentoDeCurso.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class MatriculaDto {

    //Dados que entram e saem da API

    private Long id;
    @NotNull
    private String status;
    @NotNull
    private Long cursoId;
    @NotNull
    private Long alunoId;
    @NotNull
    private LocalDate data;
}
