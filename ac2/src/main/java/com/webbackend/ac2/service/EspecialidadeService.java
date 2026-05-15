package com.webbackend.ac2.service;

import com.webbackend.ac2.dto.EspecialidadeRequest;
import com.webbackend.ac2.exception.RegraNegocioException;
import com.webbackend.ac2.exception.RecursoNaoEncontradoException;
import com.webbackend.ac2.model.Especialidade;
import com.webbackend.ac2.repository.EspecialidadeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EspecialidadeService {
    private final EspecialidadeRepository especialidadeRepository;

    public Especialidade criar(EspecialidadeRequest request) {
        validar(request);
        Especialidade especialidade = new Especialidade();
        especialidade.setNome(request.getNome().trim());
        return especialidadeRepository.save(especialidade);
    }

    public Especialidade atualizar(Long id, EspecialidadeRequest request) {
        validar(request);
        Especialidade especialidade = buscar(id);
        especialidade.setNome(request.getNome().trim());
        return especialidadeRepository.save(especialidade);
    }

    public void deletar(Long id) {
        especialidadeRepository.delete(buscar(id));
    }

    public List<Especialidade> listar() {
        return especialidadeRepository.findAll();
    }

    public Especialidade buscar(Long id) {
        return especialidadeRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Especialidade não encontrada"));
    }

    private void validar(EspecialidadeRequest request) {
        if (request.getNome() == null || request.getNome().trim().isEmpty()) {
            throw new RegraNegocioException("Nome da especialidade é obrigatório.");
        }
    }
}
