package br.com.escola.dao;

import br.com.escola.model.Aluno;
import br.com.escola.util.ConexaoMySQL;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


public class AlunoDAO {
    public List<Aluno> listar() throws SQLException {
        String sql = "SELECT matricula, nome, idade, email FROM aluno ORDER BY matricula";
        List<Aluno> alunos = new ArrayList<>();

        try (Connection conn = ConexaoMySQL.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                alunos.add(montarAluno(rs));
            }
        }
        return alunos;
    }

    public Aluno buscarPorMatricula(int matricula) throws SQLException {
        String sql = "SELECT matricula, nome, idade, email FROM aluno WHERE matricula = ?";

        try (Connection conn = ConexaoMySQL.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, matricula);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return montarAluno(rs);
                }
            }
        }
        return null; // não encontrado
    }

    public boolean inserir(Aluno aluno) throws SQLException {
        String sql = "INSERT INTO aluno (matricula, nome, idade, email) VALUES (?, ?, ?, ?)";

        try (Connection conn = ConexaoMySQL.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt   (1, aluno.getMatricula());
            stmt.setString(2, aluno.getNome());
            stmt.setInt   (3, aluno.getIdade());
            stmt.setString(4, aluno.getEmail());

            return stmt.executeUpdate() > 0;
        }
    }

    public boolean atualizar(Aluno aluno) throws SQLException {
        String sql = "UPDATE aluno SET nome = ?, idade = ?, email = ? WHERE matricula = ?";

        try (Connection conn = ConexaoMySQL.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, aluno.getNome());
            stmt.setInt   (2, aluno.getIdade());
            stmt.setString(3, aluno.getEmail());
            stmt.setInt   (4, aluno.getMatricula());

            return stmt.executeUpdate() > 0;
        }
    }

    public boolean remover(int matricula) throws SQLException {
        String sql = "DELETE FROM aluno WHERE matricula = ?";

        try (Connection conn = ConexaoMySQL.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, matricula);
            return stmt.executeUpdate() > 0;
        }
    }

    private Aluno montarAluno(ResultSet rs) throws SQLException {
        Aluno a = new Aluno();
        a.setMatricula(rs.getInt   ("matricula"));
        a.setNome     (rs.getString("nome"));
        a.setIdade    (rs.getInt   ("idade"));
        a.setEmail    (rs.getString("email"));
        return a;
    }
}
