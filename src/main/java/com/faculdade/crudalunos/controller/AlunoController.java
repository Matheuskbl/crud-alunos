package com.faculdade.crudalunos.controller;

import com.faculdade.crudalunos.model.Aluno;
import com.faculdade.crudalunos.service.AlunoService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/alunos")
public class AlunoController {
    
    private final AlunoService service;

    public AlunoController(AlunoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Aluno> listar(){
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    public Aluno buscar(@PathVariable Long id){
        return service.buscarPorID(id);
    }

    @PostMapping
    public Aluno criar(@RequestBody Aluno aluno){
        return service.salvar(aluno);
    }

    @PutMapping("/{id}")
    public Aluno atualizar(@PathVariable Long id, @RequestBody Aluno aluno){
        return service.atualizar(id, aluno);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id){
        service.deletar(id);
    }
    
}
