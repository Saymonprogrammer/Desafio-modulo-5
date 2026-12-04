package org.example.DAO;

import org.example.conexao.ConexaoSQL;
import org.example.model.Matricula;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MatriculaDAO {
    public void cadastrar(Matricula matricula){
        String sql = "INSERT INTO matricula (aluno, curso, datamatricula) VALUES (?, ?, ?);";

        try (Connection conn = ConexaoSQL.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)){

            stmt.setLong(1, matricula.getAluno().getIdAluno());
            stmt.setLong(2, matricula.getCurso().getIdCurso());
            stmt.setDate(3, Date.valueOf(matricula.getDataMatricula()));

            stmt.executeUpdate();
            System.out.println("Matricula Cadastrada com sucesso!");
        } catch (SQLException e){
            e.printStackTrace();
        }
    }

    public List<String> listar(){
        List<String> lista = new ArrayList<>();
        String sql = "SELECT m.id, a.nome AS aluno_nome, c.nome AS curso_nome, m.datamatricula " +
                "FROM matricula m " +
                "JOIN aluno a ON m.aluno = a.id " +
                "JOIN curso c ON m.curso = c.id;";

        try (Connection conn = ConexaoSQL.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()){

            while(rs.next()){
                String linha = "ID matricula: " + rs.getLong("id") +
                               " | Aluno : " + rs.getString("aluno_nome") +
                               " | Curso : " + rs.getString("curso_nome") +
                               " | Data: " + rs.getDate("datamatricula");

                lista.add(linha);
            }
        } catch (SQLException e){
            e.printStackTrace();
        }

        return lista;
    }
}
