package com.araujo.gerenciamentoDeCurso.Service;

import com.araujo.gerenciamentoDeCurso.Entity.AulaEntity;
import com.araujo.gerenciamentoDeCurso.Entity.CursoEntity;
import com.araujo.gerenciamentoDeCurso.Entity.ProfessorEntity;
import com.araujo.gerenciamentoDeCurso.Exception.NotFoundException;
import com.araujo.gerenciamentoDeCurso.Repository.IAulaRepository;
import com.araujo.gerenciamentoDeCurso.Repository.ICursoRepository;
import com.araujo.gerenciamentoDeCurso.Repository.IProfessorRepository;
import com.araujo.gerenciamentoDeCurso.dto.AulaDto;
import com.araujo.gerenciamentoDeCurso.dto.CursoDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CursoService {

    private final IProfessorRepository professorRepository;
    private final ICursoRepository cursoRepository;

    public CursoDto salvarCurso(CursoDto cursoDto) {
        ProfessorEntity  professor = professorRepository.findById(cursoDto.getProfessorId())
                .orElseThrow(() -> new NotFoundException("Professor não encontrado"));
        CursoEntity cursoEntity = CursoEntity.builder()
                .nome(cursoDto.getNome())
                .professor(professor)
                .build();
        return toDto(cursoRepository.save(cursoEntity));
    }

    public CursoDto atualizarCurso(Long id, CursoDto cursoDto) {
        ProfessorEntity  professor = professorRepository.findById(cursoDto.getProfessorId())
                .orElseThrow(() -> new NotFoundException("Professor não encontrado"));


        CursoEntity cursoEntity = cursoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Curso não encontrado"));
        cursoEntity.setNome(cursoDto.getNome());
        cursoEntity.setProfessor(professor);
        return toDto(cursoRepository.save(cursoEntity));
    }

    public CursoDto buscarCursoPorId(Long id) {
        CursoEntity cursoEntity = cursoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Curso não encontrado"));
        return toDto(cursoEntity);
    }

    public CursoDto adicionarAula(Long id, AulaDto aulaDto) {
        CursoEntity cursoEntity = cursoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Curso não encontrado"));

        AulaEntity aula = AulaEntity.builder()
                .descricao(aulaDto.getDescricao())
                .curso(cursoEntity)
                .ordem(aulaDto.getOrdem())
                .build();
        cursoEntity.getAulas().add(aula);
        return toDto(cursoRepository.save(cursoEntity));
    }

    public void deletarCurso(Long id) {
        cursoRepository.deleteById(id);
    }

    public CursoDto toDto(CursoEntity cursoEntity) {
        CursoDto cursoDto = new CursoDto();
        cursoDto.setId(cursoEntity.getId());
        cursoDto.setNome(cursoEntity.getNome());
        cursoDto.setProfessorId(cursoEntity.getProfessor().getId());

        cursoDto.setProfessorId(
                cursoEntity.getProfessor() != null ? cursoEntity.getProfessor().getId() : null
        );

        return  cursoDto;
    }

}
