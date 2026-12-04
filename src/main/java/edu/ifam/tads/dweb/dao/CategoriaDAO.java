package edu.ifam.tads.dweb.dao;

import edu.ifam.tads.dweb.model.Categoria;
import edu.ifam.tads.dweb.model.Livro;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
public class CategoriaDAO {
    public List<Categoria> listar() throws SQLException {
        List<Categoria> lista = new ArrayList<>();

        String sql = """
            select id, nome
            from categoria l;
        """;

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Categoria categoria = new Categoria();
                categoria.setId(rs.getInt("id"));
                categoria.setNome(rs.getString("nome"));

                lista.add(categoria);
            }
        }
        return lista;
    }

    public void inserir(Livro c) throws SQLException {
        String sql = "INSERT INTO livro (nome, categoria_id) " +
                "VALUES (?, ?);";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, c.getTitulo());
            stmt.setInt(2, 1);

            stmt.executeUpdate();
        }
    }

    public Categoria buscarPorId(Integer id) throws SQLException {
        Categoria categoria = new Categoria();

        String sql = """
            SELECT id, nome
            FROM categoria
            WHERE id = ?
            """;
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    categoria.setId(rs.getInt("id"));
                    categoria.setNome(rs.getString("nome"));
                    return categoria;
                }
            }
        }
        return null;
    }

    public void atualizar(Integer id) throws SQLException {

    }

    public void remover(Integer id) throws SQLException {

    }
}