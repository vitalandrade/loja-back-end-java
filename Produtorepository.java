package com.loja.repository;
 
import com.loja.exception.NotFoundException;
import com.loja.model.Produto;
 
import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
 
// Responsável por toda comunicação com o banco de dados para Produto
public class ProdutoRepository {
 
    private final Connection connection;
 
    public ProdutoRepository(Connection connection) {
        this.connection = connection;
    }
 
    // Busca todos os produtos
    public List<Produto> buscarTodos() throws SQLException {
        List<Produto> produtos = new ArrayList<>();
        String sql = "SELECT * FROM produtos ORDER BY nome";
 
        try (PreparedStatement stmt = connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
 
            while (rs.next()) {
                produtos.add(mapearProduto(rs));
            }
        }
        return produtos;
    }
 
    // Busca produto por ID
    public Optional<Produto> buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM produtos WHERE id = ?";
 
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
 
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapearProduto(rs));
                }
            }
        }
        return Optional.empty();
    }
 
    // Busca produtos por categoria
    public List<Produto> buscarPorCategoria(String categoria) throws SQLException {
        List<Produto> produtos = new ArrayList<>();
        String sql = "SELECT * FROM produtos WHERE categoria = ? ORDER BY nome";
 
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, categoria);
 
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    produtos.add(mapearProduto(rs));
                }
            }
        }
        return produtos;
    }
 
    // Busca produtos com estoque baixo
    public List<Produto> buscarEstoqueBaixo(int limite) throws SQLException {
        List<Produto> produtos = new ArrayList<>();
        String sql = "SELECT * FROM produtos WHERE estoque <= ? ORDER BY estoque ASC";
 
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, limite);
 
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    produtos.add(mapearProduto(rs));
                }
            }
        }
        return produtos;
    }
 
    // Salva um novo produto
    public Produto salvar(Produto produto) throws SQLException {
        String sql = "INSERT INTO produtos (nome, descricao, preco, estoque, categoria) VALUES (?, ?, ?, ?, ?)";
 
        try (PreparedStatement stmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, produto.getNome());
            stmt.setString(2, produto.getDescricao());
            stmt.setBigDecimal(3, produto.getPreco());
            stmt.setInt(4, produto.getEstoque());
            stmt.setString(5, produto.getCategoria());
            stmt.executeUpdate();
 
            try (ResultSet keys = stmt.getGeneratedKeys()) {
                if (keys.next()) {
                    produto.setId(keys.getInt(1));
                }
            }
        }
        return produto;
    }
 
    // Atualiza um produto existente
    public Produto atualizar(Produto produto) throws SQLException {
        String sql = "UPDATE produtos SET nome=?, descricao=?, preco=?, estoque=?, categoria=? WHERE id=?";
 
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, produto.getNome());
            stmt.setString(2, produto.getDescricao());
            stmt.setBigDecimal(3, produto.getPreco());
            stmt.setInt(4, produto.getEstoque());
            stmt.setString(5, produto.getCategoria());
            stmt.setInt(6, produto.getId());
 
            int linhasAfetadas = stmt.executeUpdate();
            if (linhasAfetadas == 0) {
                throw new NotFoundException("Produto", produto.getId());
            }
        }
        return produto;
    }
 
    // Atualiza apenas o estoque de um produto
    public void atualizarEstoque(int id, int novoEstoque) throws SQLException {
        String sql = "UPDATE produtos SET estoque = ? WHERE id = ?";
 
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, novoEstoque);
            stmt.setInt(2, id);
            stmt.executeUpdate();
        }
    }
 
    // Deleta um produto
    public void deletar(int id) throws SQLException {
        String sql = "DELETE FROM produtos WHERE id = ?";
 
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            int linhasAfetadas = stmt.executeUpdate();
 
            if (linhasAfetadas == 0) {
                throw new NotFoundException("Produto", id);
            }
        }
    }
 
    // Mapeia o ResultSet para o objeto Produto
    private Produto mapearProduto(ResultSet rs) throws SQLException {
        Produto p = new Produto();
        p.setId(rs.getInt("id"));
        p.setNome(rs.getString("nome"));
        p.setDescricao(rs.getString("descricao"));
        p.setPreco(rs.getBigDecimal("preco"));
        p.setEstoque(rs.getInt("estoque"));
        p.setCategoria(rs.getString("categoria"));
        return p;
    }
}