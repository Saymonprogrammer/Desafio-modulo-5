package org.example.model;

import javax.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Entity
public class Aluno {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String nome;

    private String email;

    private LocalDate dataNascimento;

    @OneToMany(mappedBy = "aluno")
    private List<Matricula> matriculas;

    public long getIdAluno() {return id;}
    public void setIdAluno(long id) {this.id = id;}

    public String getNomeAluno() {return nome;}
    public void setNomeAluno(String nome) {this.nome = nome;}

    public String getEmailAluno() {return email;}
    public void setEmailAluno(String email) {this.email = email;}

    public LocalDate getDataNascimentoAluno() {return dataNascimento;}
    public void setDataNascimentoAluno(LocalDate dataNascimento) {this.dataNascimento = dataNascimento;}

    @Override
    public String toString() {
        return "ID: " + id + " | Nome: " + nome + " | Email: " + email + " | Nasc: " + dataNascimento;
    }
}
