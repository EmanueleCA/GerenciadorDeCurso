package com.araujo.gerenciamentoDeCurso.Controller;

import com.araujo.gerenciamentoDeCurso.Service.MatriculaService;
import com.araujo.gerenciamentoDeCurso.dto.MatriculaDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/matricula")
@RequiredArgsConstructor
public class MatriculaController {

    private final MatriculaService matriculaService;

    @PostMapping
    public ResponseEntity<MatriculaDto> matriculaDto(@RequestBody MatriculaDto matriculaDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(matriculaService.matriculaDto(matriculaDto));
    }

    @GetMapping
    public List<MatriculaDto> listarMatriculas() {
        return matriculaService.listarMatriculas();
    }

    @GetMapping("/{id}")
    public MatriculaDto buscarMatricula(@Valid @PathVariable Long id) {
        return matriculaService.buscarMatricula(id);
    }

    @DeleteMapping("/{id}/cancelar")
    public void deleteMatricula(@Valid @PathVariable Long id) {
        matriculaService.cancelarMatricula(id);
    }
}
