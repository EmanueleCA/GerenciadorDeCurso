package com.araujo.gerenciamentoDeCurso.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class AlunoDto {

    private Long id;
    @NotNull
    private String nome;
    @NotNull
    private String email;
    @NotNull
    private LocalDate dataNascimento;
}
