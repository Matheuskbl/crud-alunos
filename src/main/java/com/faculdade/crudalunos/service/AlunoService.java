package com.faculdade.crudalunos.service;

import org.springframework.stereotype.Service;
import com.faculdade.crudalunos.model.Aluno;
import com.faculdade.crudalunos.repository.AlunoRepository;
import java.util.List;

@Service
public class AlunoService {
    
    private final AlunoRepository repository;

    public AlunoService(AlunoRepository repository) {
        this.repository = repository;
    }

    public List<Aluno> listarTodos() {
        return repository.findAll();
    }

    public Aluno salvar(Aluno aluno) {
        return repository.save(aluno);
    }

    public Aluno buscarPorID(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Aluno atualizar(Long id, Aluno alunoAtualizado) {
        return repository.findById(id).map(aluno -> {
            aluno.setNome(alunoAtualizado.getNome());
            aluno.setMatricula(alunoAtualizado.getMatricula());
            aluno.setCurso(alunoAtualizado.getCurso());
            aluno.setIdade(alunoAtualizado.getIdade());
            aluno.setEmail(alunoAtualizado.getEmail());
            return repository.save(aluno);
        }).orElse(null);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }
}
