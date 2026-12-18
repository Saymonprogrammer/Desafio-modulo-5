package org.example.model;

import javax.persistence.*;
import java.util.List;

@Entity
public class Curso {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String nome;

    private String descricao;

    private int cargaHoraria;

    @OneToMany(mappedBy = "curso")
    private List<Matricula> matriculas;

    public long getIdCurso() {return id;}
    public void setIdCurso(long id) {this.id = id;}

    public String getNomeCurso() {return nome;}
    public void setNomeCurso(String nome) {this.nome = nome;}

    public String getDescricaoCurso() {return descricao;}
    public void setDescricaoCurso(String descricao) {this.descricao = descricao;}

    public int getCargaHorariaCurso() {return cargaHoraria;}
    public void setCargaHoraria(int cargaHoraria) {this.cargaHoraria = cargaHoraria;}

    @Override
    public String toString() {
        return "ID: " + id + " | Nome: " + nome + " | Descrição: " + descricao + " | Carga Horária: " + cargaHoraria;
    }
}
