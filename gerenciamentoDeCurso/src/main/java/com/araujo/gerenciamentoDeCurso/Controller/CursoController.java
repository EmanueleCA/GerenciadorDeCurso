package com.araujo.gerenciamentoDeCurso.Controller;

import com.araujo.gerenciamentoDeCurso.Service.CursoService;
import com.araujo.gerenciamentoDeCurso.dto.AulaDto;
import com.araujo.gerenciamentoDeCurso.dto.CursoDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/curso")
@RequiredArgsConstructor
public class CursoController {

    private final CursoService cursoService;

    @PostMapping
     public ResponseEntity<CursoDto> salvarCurso(@Valid @RequestBody CursoDto cursoDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(cursoService.salvarCurso(cursoDto));
    }

    @GetMapping("/{id}")
    public CursoDto buscarPorId(@PathVariable Long id) {
        return cursoService.buscarCursoPorId(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CursoDto> atualizarCurso(@PathVariable Long id, @Valid @RequestBody CursoDto cursoDto) {
        return ResponseEntity.ok(cursoService.atualizarCurso(id, cursoDto));
    }

    @PostMapping("/{id}/aulas")
    public ResponseEntity<CursoDto> adicionarAula(@PathVariable Long id, @Valid @RequestBody AulaDto aulaDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(cursoService.adicionarAula(id, aulaDto));
    }

    @DeleteMapping("/{id}")
    public void deletarCurso(@PathVariable Long id) {
        cursoService.deletarCurso(id);
    }
}
