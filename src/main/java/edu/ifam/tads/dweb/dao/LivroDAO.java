package edu.ifam.tads.dweb.dao;

import edu.ifam.tads.dweb.model.Categoria;
import edu.ifam.tads.dweb.model.Livro;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
public class LivroDAO {
    public List<Livro> listar() throws SQLException {
        List<Livro> lista = new ArrayList<>();

        String sql = """
            select l.id, l.titulo, l.autor, l.anoPublicacao, c.id, c.nome
            from livros l
            inner join categoria c on l.id = c.id;
        """;

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Livro livro = new Livro();
                livro.setId(rs.getInt("l.id"));
                livro.setTitulo(rs.getString("l.titulo"));
                livro.setAutor(rs.getString("l.autor"));
                livro.setAnoPublicacao(rs.getString("l.anoPublicacao"));

                Categoria categoria = new Categoria();
                categoria.setId(rs.getInt("c.id"));
                categoria.setNome(rs.getString("c.nome"));

                livro.setCategoria(categoria);

                lista.add(livro);
            }
        }
        return lista;
    }

    public void inserir(Livro c) throws SQLException {
        String sql = """
            INSERT INTO livros (id, titulo, autor, anopublicacao, categoria)
            VALUES (null, ?, ?, ?, ?);
        """;

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, c.getTitulo());
            stmt.setString(2, c.getAutor());
            stmt.setString(3, c.getAnoPublicacao());
            stmt.setString(4, c.getCategoria().getNome());

            stmt.executeUpdate();
        }
    }

    public Livro buscarPorId(Integer id) throws SQLException {
        return new Livro();
    }

    public void atualizar(Integer id) throws SQLException {

    }

    public void remover(Integer id) throws SQLException {

    }
}