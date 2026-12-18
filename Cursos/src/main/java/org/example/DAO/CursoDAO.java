package org.example.DAO;

import org.example.conexao.ConexaoSQL;
import org.example.model.Aluno;
import org.example.model.Curso;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CursoDAO {
    public void cadastrarCurso(Curso curso){
        String sql = "INSERT INTO curso (nome, descricao, cargahoraria) VALUES (?, ?, ?);";
        try (Connection conn = ConexaoSQL.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)){

            stmt.setString(1, curso.getNomeCurso());
            stmt.setString(2, curso.getDescricaoCurso());
            stmt.setInt(3, curso.getCargaHorariaCurso());

            stmt.executeUpdate();
            System.out.println("Curso cadastrado com sucesso!");

        } catch (SQLException e){
            e.printStackTrace();
        }
    }

    public List<Curso> listarCursos(){
        List<Curso> cursos = new ArrayList<>();
        String sql = "SELECT * FROM curso;";

        try (Connection conn = ConexaoSQL.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()){

            while(rs.next()){
                Curso curso = new Curso();
                curso.setIdCurso(rs.getLong("id"));
                curso.setNomeCurso(rs.getString("nome"));
                curso.setDescricaoCurso(rs.getString("descricao"));
                curso.setCargaHoraria(rs.getInt("cargahoraria"));
                cursos.add(curso);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return cursos;
    }

    public List<Curso> buscarCursoPorNome(String nome){
        List<Curso> lista = new ArrayList<>();
        String sql = "SELECT * FROM curso WHERE nome ILIKE ?;";
        try (Connection conn = ConexaoSQL.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)){

            stmt.setString(1, "%"+nome+"%");
            ResultSet rs = stmt.executeQuery();

            while (rs.next()){
                Curso curso = new Curso();
                curso.setIdCurso(rs.getLong("id"));
                curso.setNomeCurso(rs.getString("nome"));
                curso.setDescricaoCurso(rs.getString("descricao"));
                curso.setCargaHoraria(rs.getInt("cargahoraria"));
                lista.add(curso);
            }
        } catch (SQLException e){
            e.printStackTrace();
        }
        return lista;
    }

    public List<String> gerarRelatorioEngajamento(){
        List<String> relatorio = new ArrayList<>();
        String sql = "SELECT c.nome AS curso_nome, "+
                     "COUNT(m.id) AS total_alunos, " +
                     "COALESCE(AVG(EXTRACT(YEAR FROM AGE(CURRENT_DATE, a.datanascimento))), 0) AS media_idade, " +
                     "COUNT(CASE WHEN m.datamatricula >= CURRENT_DATE - INTERVAL '30 DAYS' THEN 1 END) AS ultimos_30_dias " +
                     "FROM curso c " +
                     "LEFT JOIN matricula m ON c.id = m.curso " +
                     "LEFT JOIN aluno a ON m.aluno = a.id " +
                     "GROUP BY c.id, c.nome " +
                     "ORDER BY total_alunos DESC;";

        try (Connection conn = ConexaoSQL.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()){

            while (rs.next()){
                String linha = "Curso: " + rs.getString("curso_nome") +
                               "| Total de Alunos: " + rs.getInt("total_alunos") +
                               "| Média de Idade: " + rs.getDouble("media_idade") + " anos" +
                               "| Matriculados (últimos 30 dias): " + rs.getInt("ultimos_30_dias");
                relatorio.add(linha);
            }
        } catch (SQLException e){
            e.printStackTrace();
        }
        return relatorio;
    }
}
