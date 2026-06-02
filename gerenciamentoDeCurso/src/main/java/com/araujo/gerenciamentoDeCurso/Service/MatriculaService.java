package com.araujo.gerenciamentoDeCurso.Service;

import com.araujo.gerenciamentoDeCurso.Entity.AlunoEntity;
import com.araujo.gerenciamentoDeCurso.Entity.CursoEntity;
import com.araujo.gerenciamentoDeCurso.Entity.MatriculaEntity;
import com.araujo.gerenciamentoDeCurso.Exception.NotFoundException;
import com.araujo.gerenciamentoDeCurso.Repository.IAlunoRepository;
import com.araujo.gerenciamentoDeCurso.Repository.ICursoRepository;
import com.araujo.gerenciamentoDeCurso.Repository.IMatriculaRepository;
import com.araujo.gerenciamentoDeCurso.dto.MatriculaDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MatriculaService {

    private final IAlunoRepository alunoRepository;
    private final ICursoRepository cursoRepository;
    private final IMatriculaRepository matriculaRepository;

    public MatriculaDto matriculaDto(MatriculaDto dto){
        AlunoEntity alunoEntity = alunoRepository.findById(dto.getAlunoId())
                .orElseThrow(() -> new NotFoundException("Aluno não encontrado"));

        CursoEntity cursoEntity = cursoRepository.findById(dto.getCursoId())
                .orElseThrow(() -> new NotFoundException("Curso não encontrado"));

        MatriculaEntity matriculaEntity = MatriculaEntity.builder()
                .status("Matriculado")
                .dataMatricula(LocalDate.now())
                .aluno(alunoEntity)
                .curso(cursoEntity)
                .build();
        return toDto(matriculaRepository.save(matriculaEntity));
    }

    public List<MatriculaDto> listarMatriculas() {
        return matriculaRepository.findAll()
                .stream()
                .map(this::toDto)
                .toList();

    }

    public MatriculaDto buscarMatricula(Long id){
        MatriculaEntity matricula = matriculaRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Matricula inexistente"));
        return toDto(matricula);
    }

    public MatriculaDto cancelarMatricula(Long id){
        MatriculaEntity matricula = matriculaRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Matricula inexistente"));
        matricula.setStatus("Cancelado");
        return toDto (matriculaRepository.save(matricula));

    }

    public MatriculaDto toDto(MatriculaEntity matriculaEntity) {
        MatriculaDto dto = new MatriculaDto();
        dto.setId(matriculaEntity.getId());
        dto.setData(matriculaEntity.getDataMatricula());
        dto.setStatus(matriculaEntity.getStatus());
        dto.setAlunoId(
                matriculaEntity.getAluno() != null ? matriculaEntity.getAluno().getId() : null
        );
        dto.setCursoId(
                matriculaEntity.getCurso() != null ? matriculaEntity.getCurso().getId() : null
        );

        return dto;
    }
}
