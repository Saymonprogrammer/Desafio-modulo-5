package org.example.model;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
public class Matricula {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @ManyToOne
    @JoinColumn(name = "aluno")
    private Aluno aluno;

    @ManyToOne
    @JoinColumn(name = "curso")
    private Curso curso;

    private LocalDate dataMatricula;

    public long getId() {return id;}
    public void setId(long id) {this.id = id;}

    public Aluno getAluno() {return aluno;}
    public void setAluno(Aluno aluno) {this.aluno = aluno;}

    public Curso getCurso() {return curso;}
    public void setCurso(Curso curso) {this.curso = curso;}

    public LocalDate getDataMatricula() {return dataMatricula;}
    public void setDataMatricula(LocalDate dataMatricula) {this.dataMatricula = dataMatricula;}
}
