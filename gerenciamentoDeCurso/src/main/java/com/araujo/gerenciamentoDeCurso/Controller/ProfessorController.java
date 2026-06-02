package com.araujo.gerenciamentoDeCurso.Controller;

import com.araujo.gerenciamentoDeCurso.Entity.ProfessorEntity;
import com.araujo.gerenciamentoDeCurso.Service.ProfessorService;
import com.araujo.gerenciamentoDeCurso.dto.ProfessorDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/professor")
@RequiredArgsConstructor
public class ProfessorController {
    private final ProfessorService professorService;

    @PostMapping
    public ResponseEntity<ProfessorDto> salvar(@RequestBody @Valid ProfessorDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(professorService.salvarProfessor(dto));
    }

    @GetMapping
    public List<ProfessorDto> listarProfessor() {
        return professorService.listarProfessor();
    }

    @GetMapping("/{id}")
    public ProfessorDto buscarPorId(@PathVariable Long id) {
        return professorService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProfessorEntity> atualizarProfessor(@PathVariable Long id, @Valid @RequestBody ProfessorDto professorDto) {
        return ResponseEntity.ok(professorService.atualizarProfessor(id, professorDto));
    }

    @DeleteMapping("/{id}")
    public void deletarProfessor(@PathVariable Long id) {
        professorService.deletarProfessor(id);
    }
}
