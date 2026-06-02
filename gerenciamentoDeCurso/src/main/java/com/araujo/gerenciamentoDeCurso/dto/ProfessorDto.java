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
public class ProfessorDto {

    //Dados que entram e saem da API

    private Long id;
    @NotNull
    private String nome;
    @NotNull
    private String especialidade;
    @NotNull
    private String email;
}


