package com.araujo.gerenciamentoDeCurso.Controller;

import com.araujo.gerenciamentoDeCurso.Service.AlunoService;
import com.araujo.gerenciamentoDeCurso.dto.AlunoDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/aluno")
@RequiredArgsConstructor
public class AlunoController {

    private final AlunoService alunoService;

    @PostMapping
    public ResponseEntity<AlunoDto> salvarAluno(@Valid @RequestBody AlunoDto alunoDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(alunoService.salvarAluno(alunoDto));
    }

    @GetMapping
    public List<AlunoDto> listarAlunos() {
        return alunoService.listarAlunos();
    }

    @GetMapping("/{id}")
    public AlunoDto buscarAluno(@PathVariable Long id) {
        return alunoService.buscarAluno(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AlunoDto> atualizarAluno(@PathVariable Long id, @Valid @RequestBody AlunoDto alunoDto) {
        return ResponseEntity.ok(alunoService.atualizarAluno(id, alunoDto));
    }

    @DeleteMapping("/{id}")
    public void deletarAluno(@PathVariable Long id) {
        alunoService.deletarAluno(id);
    }
}
