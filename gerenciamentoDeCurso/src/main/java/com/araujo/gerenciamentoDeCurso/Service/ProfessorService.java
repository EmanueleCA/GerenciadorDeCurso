package com.araujo.gerenciamentoDeCurso.Service;

import com.araujo.gerenciamentoDeCurso.Entity.ProfessorEntity;
import com.araujo.gerenciamentoDeCurso.Exception.NotFoundException;
import com.araujo.gerenciamentoDeCurso.Repository.IProfessorRepository;
import com.araujo.gerenciamentoDeCurso.dto.ProfessorDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

import static java.util.Arrays.stream;

@Service
@RequiredArgsConstructor
public class ProfessorService {

    private final IProfessorRepository professorRepository;

    public ProfessorDto salvarProfessor(ProfessorDto professorDto) {
        ProfessorEntity entity = ProfessorEntity.builder()
                .nome(professorDto.getNome())
                .email(professorDto.getEmail())
                .especialidade(professorDto.getEspecialidade())
                .build();
        return toDto(professorRepository.save(entity));
    }

    public List<ProfessorDto> listarProfessor() {
        return professorRepository.findAll()       // 1. busca List<ProfessorEntity> no banco
                .stream()                          // 2. transforma a lista em um fluxo de elementos
                .map(this::toDto)                  // 3. para cada entity, chama o toDto
                .toList();                         // 4. coleta o resultado de volta em uma List<ProfessorDto>
    }

    public ProfessorDto buscarPorId(Long id) {
        ProfessorEntity entity = professorRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Professor não encontrado"));
        return toDto(entity); // converte antes de retornar
    }

    public ProfessorEntity atualizarProfessor(Long id, ProfessorDto professorDto) {
        ProfessorEntity professorEntity = professorRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Professor não encontrado"));
        professorEntity.setNome(professorDto.getNome());
        professorEntity.setEmail(professorDto.getEmail());
        professorEntity.setEspecialidade(professorDto.getEspecialidade());
        professorRepository.save(professorEntity);
        return professorEntity;
    }

    public void deletarProfessor(Long id) {
        professorRepository.deleteById(id);
    }

    //recebe uma entity e devolve uma dto
    private ProfessorDto toDto(ProfessorEntity entity) {
        ProfessorDto dto = new ProfessorDto();
        dto.setId(entity.getId());
        dto.setNome(entity.getNome());
        dto.setEmail(entity.getEmail());
        dto.setEspecialidade(entity.getEspecialidade());
        return dto;
    }
}
