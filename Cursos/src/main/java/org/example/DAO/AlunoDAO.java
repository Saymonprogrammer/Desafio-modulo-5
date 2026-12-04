package org.example.DAO;

import org.example.conexao.ConexaoSQL;
import org.example.model.Aluno;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AlunoDAO {
    public void cadastrarAluno(Aluno aluno){
        String sql = "INSERT INTO aluno (nome, email, datanascimento) VALUES (?, ?, ?);";
        try (Connection conn = ConexaoSQL.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)){

            stmt.setString(1, aluno.getNomeAluno());
            stmt.setString(2, aluno.getEmailAluno());
            stmt.setDate(3, java.sql.Date.valueOf(aluno.getDataNascimentoAluno()));

            stmt.executeUpdate();
            System.out.println("Aluno cadastrado com sucesso!");

        } catch (SQLException e){
            e.printStackTrace();
        }
    }

    public List<Aluno> listarAlunos(){
        List<Aluno> alunos = new ArrayList<>();
        String sql = "SELECT * FROM aluno;";

        try (Connection conn = ConexaoSQL.conectar();
        PreparedStatement stmt = conn.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery()){

            while(rs.next()){
                Aluno aluno = new Aluno();
                aluno.setIdAluno(rs.getLong("id"));
                aluno.setNomeAluno(rs.getString("nome"));
                aluno.setEmailAluno(rs.getString("email"));
                aluno.setDataNascimentoAluno(rs.getDate("datanascimento").toLocalDate());
                alunos.add(aluno);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return alunos;
    }

    public Aluno buscarAlunoPorEmail(String email){
        String sql = "SELECT * FROM aluno WHERE email = ?;";
        try (Connection conn = ConexaoSQL.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)){

            stmt.setString(1, email);
            ResultSet rs = stmt.executeQuery();

            if(rs.next()){
                Aluno aluno = new Aluno();
                aluno.setIdAluno(rs.getLong("id"));
                aluno.setNomeAluno(rs.getString("nome"));
                aluno.setEmailAluno(rs.getString("email"));
                aluno.setDataNascimentoAluno(rs.getDate("datanascimento").toLocalDate());
                return aluno;
            }
        } catch (SQLException e){
            e.printStackTrace();
        }
        return null;
    }

    public List<Aluno> buscarAlunoPorNome(String nome){
        List<Aluno> lista = new ArrayList<>();
        String sql = "SELECT * FROM aluno WHERE nome ILIKE ?;";
        try (Connection conn = ConexaoSQL.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)){

            stmt.setString(1, "%"+nome+"%");
            ResultSet rs = stmt.executeQuery();

            while (rs.next()){
                Aluno aluno = new Aluno();
                aluno.setIdAluno(rs.getLong("id"));
                aluno.setNomeAluno(rs.getString("nome"));
                aluno.setEmailAluno(rs.getString("email"));
                aluno.setDataNascimentoAluno(rs.getDate("datanascimento").toLocalDate());
                lista.add(aluno);
            }
        } catch (SQLException e){
            e.printStackTrace();
        }
        return lista;
    }
}
