package com.faculdade.crudalunos.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
public class Aluno {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O nome é obrigatório")
    private String nome;

    @NotBlank(message = "A matrícula é obrigatória")
    @Column(unique = true)
    private String matricula;

    @NotBlank(message = "O curso é obrigatório")
    private String curso;

    @Min(value = 16, message = "O aluno deve ter pelo menos 16 anos")
    private int idade;

    @Email(message = "E-mail inválido")
    private String email;

    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getMatricula() { return matricula; }
    public void setMatricula(String matricula) { this.matricula = matricula; }

    public String getCurso() { return curso; }
    public void setCurso(String curso) { this.curso = curso; }

    public int getIdade() { return idade; }
    public void setIdade(int idade) { this.idade = idade; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}
