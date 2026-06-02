package com.araujo.gerenciamentoDeCurso.Service;

import com.araujo.gerenciamentoDeCurso.Entity.AlunoEntity;
import com.araujo.gerenciamentoDeCurso.Exception.NotFoundException;
import com.araujo.gerenciamentoDeCurso.Repository.IAlunoRepository;
import com.araujo.gerenciamentoDeCurso.dto.AlunoDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AlunoService {

    private final IAlunoRepository alunoRepository;

    public AlunoDto salvarAluno(AlunoDto alunoDto) {
        AlunoEntity alunoEntity = AlunoEntity.builder()
                .nome(alunoDto.getNome())
                .email(alunoDto.getEmail())
                .email(alunoDto.getEmail())
                .dataNascimento(alunoDto.getDataNascimento())
                .build();
        return toDto(alunoRepository.save(alunoEntity));
    }

    public List<AlunoDto> listarAlunos() {
        return alunoRepository.findAll()
                .stream()
                .map(this::toDto)
                .toList();
    }

    public AlunoDto buscarAluno(Long id) {
        AlunoEntity alunoEntity = alunoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Aluno não encontrado"));
        return toDto(alunoEntity);
    }

    public AlunoDto atualizarAluno(Long id, AlunoDto alunoDto) {
        AlunoEntity alunoEntity = alunoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Aluno não encontrado"));
        alunoEntity.setNome(alunoDto.getNome());
        alunoEntity.setEmail(alunoDto.getEmail());
        alunoEntity.setDataNascimento(alunoDto.getDataNascimento());
        return toDto(alunoRepository.save(alunoEntity));
    }

    public void deletarAluno(Long id) {
        alunoRepository.deleteById(id);
    }

    private AlunoDto toDto(AlunoEntity alunoEntity) {
        AlunoDto dto = new AlunoDto();
        dto.setId(alunoEntity.getId());
        dto.setNome(alunoEntity.getNome());
        dto.setEmail(alunoEntity.getEmail());
        dto.setDataNascimento(alunoEntity.getDataNascimento());
        return dto;
    }
}
