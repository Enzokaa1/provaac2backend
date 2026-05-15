package com.webbackend.ac2.service;

import com.webbackend.ac2.dto.TutorRequest;
import com.webbackend.ac2.exception.RegraNegocioException;
import com.webbackend.ac2.exception.RecursoNaoEncontradoException;
import com.webbackend.ac2.model.Tutor;
import com.webbackend.ac2.repository.TutorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TutorService {
    private final TutorRepository tutorRepository;

    public Tutor criar(TutorRequest request) {
        validar(request);
        Tutor tutor = new Tutor();
        tutor.setNome(request.getNome().trim());
        tutor.setTelefone(request.getTelefone());
        return tutorRepository.save(tutor);
    }

    public Tutor atualizar(Long id, TutorRequest request) {
        validar(request);
        Tutor tutor = buscar(id);
        tutor.setNome(request.getNome().trim());
        tutor.setTelefone(request.getTelefone());
        return tutorRepository.save(tutor);
    }

    public void deletar(Long id) {
        Tutor tutor = buscar(id);
        if (!tutor.getAnimais().isEmpty()) {
            throw new RegraNegocioException("Não é possível deletar tutor com animais vinculados.");
        }
        tutorRepository.delete(tutor);
    }

    public List<Tutor> listar() {
        return tutorRepository.findAll();
    }

    public Tutor buscar(Long id) {
        return tutorRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Tutor não encontrado"));
    }

    private void validar(TutorRequest request) {
        if (request.getNome() == null || request.getNome().trim().isEmpty()) {
            throw new RegraNegocioException("Nome do tutor é obrigatório.");
        }
    }
}
